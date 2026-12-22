import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Component, OnInit, computed, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { AuthService } from '../core/auth.service';

interface DashboardResumen {
  totalEstudiantes: number;
  totalDocentes: number;
  totalGrupos: number;
  totalMaterias: number;
  totalTalleres: number;
  totalIncidencias: number;
}

@Component({
  selector: 'app-dashboard-page',
  imports: [RouterLink],
  templateUrl: './dashboard.page.html'
})
export class DashboardPage implements OnInit {
  private readonly http = inject(HttpClient);
  readonly auth = inject(AuthService);
  readonly resumen = signal<DashboardResumen | null>(null);
  readonly loading = signal(true);
  readonly error = signal('');
  readonly fecha = new Intl.DateTimeFormat('es-PE', {
    day: 'numeric', month: 'long', year: 'numeric'
  }).format(new Date());

  readonly metrics = computed(() => {
    const r = this.resumen();
    return [
      { label: 'Estudiantes', value: r?.totalEstudiantes, icon: '◉', color: 'green', detail: 'Registrados' },
      { label: 'Docentes', value: r?.totalDocentes, icon: '♙', color: 'blue', detail: 'Personal académico' },
      { label: 'Grupos', value: r?.totalGrupos, icon: '▤', color: 'gold', detail: 'Secciones' },
      { label: 'Materias', value: r?.totalMaterias, icon: '◇', color: 'rose', detail: 'Asignaturas' },
      { label: 'Talleres', value: r?.totalTalleres, icon: '✧', color: 'green', detail: 'Actividades' },
      { label: 'Incidencias', value: r?.totalIncidencias, icon: '!', color: 'gold', detail: 'Registros' }
    ];
  });

  readonly quickLinks = [
    { label: 'Estudiantes', caption: 'Matrículas y datos', icon: '◉', path: '/estudiantes' },
    { label: 'Asistencias', caption: 'Control diario', icon: '◷', path: '/asistencias' },
    { label: 'Calificaciones', caption: 'Notas por bimestre', icon: '▥', path: '/calificaciones' },
    { label: 'Grupos', caption: 'Organización escolar', icon: '▤', path: '/grupos' }
  ];

  ngOnInit(): void { this.cargarResumen(); }
  cargarResumen(): void {
    this.loading.set(true);
    this.error.set('');
    this.http.get<DashboardResumen>('/api/dashboard/resumen').subscribe({
      next: data => { this.resumen.set(data); this.loading.set(false); },
      error: (error: HttpErrorResponse) => {
        this.loading.set(false);
        this.error.set(error.status === 0
          ? 'No se pudo conectar con Spring Boot.'
          : 'No se pudo cargar el resumen institucional.');
      }
    });
  }
}
