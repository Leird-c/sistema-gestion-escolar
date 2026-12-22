import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Component, OnInit, computed, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { Observable, forkJoin, map, of, switchMap } from 'rxjs';
import { AuthService } from '../core/auth.service';
import { FieldDef, MODULES } from '../core/module-catalog';

type ApiRow = Record<string, unknown> & { id?: number };
type InputValue = string | number | boolean | null;

@Component({
  selector: 'app-module-page',
  imports: [RouterLink, FormsModule],
  templateUrl: './module.page.html',
  styleUrl: './module.page.css'
})
export class ModulePage implements OnInit {
  private readonly http = inject(HttpClient);
  private readonly route = inject(ActivatedRoute);
  readonly auth = inject(AuthService);
  readonly cfg = MODULES[this.route.snapshot.routeConfig?.path ?? 'estudiantes'];
  readonly records = signal<ApiRow[]>([]);
  readonly loading = signal(false);
  readonly saving = signal(false);
  readonly message = signal('');
  readonly error = signal('');
  readonly search = signal('');
  readonly editorOpen = signal(false);
  readonly editingId = signal<number | null>(null);
  readonly choices = signal<Record<string, ApiRow[]>>({});
  form: Record<string, InputValue> = {};

  readonly filtered = computed(() => {
    const q = this.search().toLowerCase().trim();
    return q ? this.records().filter(item =>
      this.cfg.columns.some(col => this.display(item[col]).toLowerCase().includes(q))) : this.records();
  });
  readonly canWrite = computed(() => this.cfg.writeRoles.includes(this.auth.session()?.rol ?? ''));
  readonly canEdit = computed(() => this.canWrite() && this.cfg.allowEdit !== false);

  ngOnInit(): void { this.load(); this.loadChoices(); }

  // Para PADRE se emplean endpoints por hijo; evita descargar listados globales
  // de calificaciones, asistencias e incidencias en el navegador.
  private listRequest(): Observable<ApiRow[]> {
    const me = this.auth.session();
    const role = me?.rol;
    if (role === 'PADRE' && me?.id && this.cfg.key === 'estudiantes') {
      return this.http.get<ApiRow[]>(`/api/estudiantes/padre/${me.id}`);
    }
    if (role === 'PADRE' && me?.id && ['asistencias','calificaciones','incidencias'].includes(this.cfg.key)) {
      return this.http.get<ApiRow[]>(`/api/estudiantes/padre/${me.id}`).pipe(
        switchMap(children => children.length
          ? forkJoin(children.map(child => this.http.get<ApiRow[]>(`${this.cfg.endpoint}/estudiante/${child.id}`)))
            .pipe(map(parts => parts.flat()))
          : of([]))
      );
    }
    if (role === 'DOCENTE' && me?.id && this.cfg.key === 'asignaciones') {
      return this.http.get<ApiRow[]>(`${this.cfg.endpoint}/docente/${me.id}`);
    }
    if (role === 'DOCENTE' && me?.id && this.cfg.key === 'horarios') {
      return this.http.get<ApiRow[]>(`${this.cfg.endpoint}/docente/${me.id}`);
    }
    return this.http.get<ApiRow[]>(this.cfg.endpoint);
  }

  load(): void {
    this.loading.set(true); this.error.set('');
    this.listRequest().subscribe({
      next: data => { this.records.set(data); this.loading.set(false); },
      error: error => { this.error.set(this.describeError(error)); this.loading.set(false); }
    });
  }

  private loadChoices(): void {
    const refs = [...new Set(this.cfg.fields.filter(f => f.kind === 'relation').map(f => f.reference!))];
    for (const reference of refs) {
      // /api/usuarios/** solo está permitido para ADMIN en Spring Security.
      if (reference === 'usuarios' && this.auth.session()?.rol !== 'ADMIN') continue;
      const url = reference === 'estudiantes' && this.auth.session()?.rol === 'PADRE'
        ? `/api/estudiantes/padre/${this.auth.session()?.id}` : `/api/${reference}`;
      this.http.get<ApiRow[]>(url).subscribe({
        next: data => this.choices.update(old => ({...old, [reference]: data})),
        error: () => { /* Se mantiene el formulario; hay opción de introducir el ID. */ }
      });
    }
  }

  optionsFor(field: FieldDef): ApiRow[] {
    const all = this.choices()[field.reference ?? ''] ?? [];
    return field.roleFilter ? all.filter(item => item['rol'] === field.roleFilter) : all;
  }

  titleForColumn(key: string): string { return this.cfg.fields.find(field => field.key === key)?.label ?? key; }
  display(value: unknown): string {
    if (value === null || value === undefined || value === '') return '—';
    if (typeof value === 'boolean') return value ? 'Sí' : 'No';
    if (typeof value !== 'object') return String(value);
    const obj = value as ApiRow;
    if (obj['docente'] && obj['materia'] && obj['grupo']) {
      return `${this.display(obj['docente'])} · ${this.display(obj['materia'])} · ${this.display(obj['grupo'])}`;
    }
    if (obj['nombre']) return `${obj['nombre']}${obj['apellido'] ? ' ' + obj['apellido'] : ''}`;
    return obj.id === undefined ? '—' : `#${obj.id}`;
  }

  openNew(): void {
    if (!this.canWrite()) return;
    this.editingId.set(null); this.message.set(''); this.error.set('');
    this.form = {};
    for (const field of this.cfg.fields) {
      this.form[field.key] = field.kind === 'checkbox' ? true : '';
    }
    if (this.cfg.key === 'usuarios') this.form['activo'] = true;
    if (this.cfg.key === 'grupos') this.form['anioLectivo'] = new Date().getFullYear();
    if (['asistencias','incidencias'].includes(this.cfg.key)) this.form['fecha'] = new Date().toISOString().slice(0,10);
    if (['asignaciones','incidencias','talleres'].includes(this.cfg.key) && this.auth.session()?.rol === 'DOCENTE') {
      this.form['docente'] = this.auth.session()?.id ?? '';
    }
    this.editorOpen.set(true);
  }

  openEdit(row: ApiRow): void {
    if (!this.canEdit() || row.id === undefined) return;
    this.editingId.set(row.id); this.message.set(''); this.error.set(''); this.form = {};
    for (const field of this.cfg.fields) {
      const value = row[field.key];
      this.form[field.key] = field.kind === 'password' ? '' :
        field.kind === 'relation' ? (value && typeof value === 'object' ? (value as ApiRow).id ?? '' : '') :
        (typeof value === 'string' || typeof value === 'number' || typeof value === 'boolean' ? value : '');
    }
    this.editorOpen.set(true);
  }

  cancelEdit(): void { this.editorOpen.set(false); this.error.set(''); }

  save(): void {
    if (!this.canWrite() || this.saving()) return;
    for (const field of this.cfg.fields) {
      const value = this.form[field.key];
      if (field.required && (value === '' || value === null || value === undefined)) {
        this.error.set(`Completa el campo «${field.label}».`); return;
      }
    }
    if (this.cfg.key === 'usuarios' && this.editingId() === null && !this.form['password']) {
      this.error.set('Debes indicar una contraseña para el usuario nuevo.'); return;
    }
    const body: ApiRow = {};
    for (const field of this.cfg.fields) {
      const value = this.form[field.key];
      if (field.kind === 'password' && this.editingId() !== null && !value) continue;
      if (field.kind === 'relation') {
        body[field.key] = value === '' || value == null ? null : {id: Number(value)};
      } else if (field.kind === 'number') {
        body[field.key] = value === '' || value == null ? null : Number(value);
      } else if (field.kind === 'checkbox') {
        body[field.key] = Boolean(value);
      } else {
        body[field.key] = value === '' && !field.required ? null : value;
      }
    }
    this.saving.set(true); this.error.set('');
    const id = this.editingId();
    const request = id === null
      ? this.http.post<ApiRow>(this.cfg.endpoint, body)
      : this.http.put<ApiRow>(`${this.cfg.endpoint}/${id}`, body);
    request.subscribe({
      next: () => { this.saving.set(false); this.editorOpen.set(false); this.message.set('Registro guardado.'); this.load(); },
      error: error => { this.saving.set(false); this.error.set(this.describeError(error)); }
    });
  }

  remove(row: ApiRow): void {
    if (!this.canWrite() || row.id === undefined) return;
    if (!confirm(`¿Eliminar el registro #${row.id}?`)) return;
    this.error.set('');
    this.http.delete(`${this.cfg.endpoint}/${row.id}`, { responseType: 'text' }).subscribe({
      next: () => { this.message.set('Registro eliminado.'); this.load(); },
      error: error => this.error.set(this.describeError(error))
    });
  }

  private describeError(error: unknown): string {
    if (error instanceof HttpErrorResponse) {
      if (error.status === 0) return 'No se pudo conectar al servidor Spring Boot.';
      if (error.status === 403) return 'Tu perfil no tiene permiso para esta acción.';
      if (error.status === 401) return 'La sesión ha expirado; inicia sesión nuevamente.';
      const payload: unknown = error.error;
      if (payload && typeof payload === 'object' && 'mensaje' in payload && typeof payload.mensaje === 'string') return payload.mensaje;
      return `No se completó la operación (HTTP ${error.status}).`;
    }
    return 'Ocurrió un error inesperado.';
  }
}
