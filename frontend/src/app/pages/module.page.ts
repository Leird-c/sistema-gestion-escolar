import { Component, computed, inject } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { ActivatedRoute, RouterLink } from '@angular/router';

@Component({
  selector: 'app-module-page',
  imports: [RouterLink],
  template: `
    <main class="dashboard module-page">
      <div class="page-heading">
        <div>
          <p class="eyebrow">GESTIÓN ESCOLAR / MÓDULOS</p>
          <h1>{{ title() }}</h1>
          <p class="page-subtitle">{{ description() }}</p>
        </div>
        <span class="sample-pill">Vista preliminar</span>
      </div>
      <section class="module-intro" aria-label="Estado del módulo">
        <span class="module-intro-icon" aria-hidden="true">{{ icon() }}</span>
        <div>
          <p class="eyebrow">NAVEGACIÓN HABILITADA</p>
          <h2>Módulo de {{ title().toLowerCase() }}</h2>
          <p>Esta página ya tiene una ruta propia y está integrada con el menú de Aula.
             Los formularios, tablas y la conexión al backend se añadirán en los próximos commits.</p>
          <a routerLink="/dashboard" class="module-back">← Regresar al panel general</a>
        </div>
      </section>
      <footer class="page-footer">Aula · Sistema de Gestión Escolar
        <span>Frontend Angular · Sin datos reales todavía</span>
      </footer>
    </main>
  `
})
export class ModulePage {
  private readonly route = inject(ActivatedRoute);
  private readonly data = toSignal(this.route.data, { initialValue: this.route.snapshot.data });

  readonly title = computed(() => String(this.data()['title'] ?? 'Módulo'));
  readonly description = computed(() => String(this.data()['description'] ?? 'Gestión académica'));
  readonly icon = computed(() => String(this.data()['icon'] ?? '◇'));
}
