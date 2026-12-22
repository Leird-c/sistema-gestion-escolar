import { Component, computed, inject, signal } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { NavigationEnd, Router, RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { filter, map } from 'rxjs';
import { AuthService } from './core/auth.service';

interface NavItem { label: string; icon: string; path: string; roles?: readonly string[] }
interface NavGroup { title: string; items: NavItem[] }

@Component({
  selector: 'app-root',
  imports: [RouterLink, RouterLinkActive, RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  private readonly router = inject(Router);
  readonly auth = inject(AuthService);
  readonly sidebarOpen = signal(false);

  readonly navigationGroups: NavGroup[] = [
    { title: 'GENERAL', items: [
      { label: 'Panel general', icon: '▦', path: '/dashboard' }
    ] },
    { title: 'GESTIÓN ACADÉMICA', items: [
      { label: 'Estudiantes', icon: '◉', path: '/estudiantes' },
      { label: 'Grupos', icon: '▤', path: '/grupos' },
      { label: 'Materias', icon: '◇', path: '/materias' },
      { label: 'Asignaciones', icon: '⇄', path: '/asignaciones', roles: ['ADMIN', 'DOCENTE'] },
      { label: 'Asistencias', icon: '◷', path: '/asistencias' },
      { label: 'Calificaciones', icon: '▥', path: '/calificaciones' },
      { label: 'Horarios', icon: '▧', path: '/horarios', roles: ['ADMIN', 'DOCENTE'] }
    ] },
    { title: 'ADMINISTRACIÓN', items: [
      { label: 'Usuarios', icon: '♙', path: '/usuarios', roles: ['ADMIN'] },
      { label: 'Talleres', icon: '✧', path: '/talleres' },
      { label: 'Incidencias', icon: '!', path: '/incidencias' }
    ] }
  ];

  private readonly currentUrl = toSignal(
    this.router.events.pipe(
      filter((event): event is NavigationEnd => event instanceof NavigationEnd),
      map(event => event.urlAfterRedirects)
    ),
    { initialValue: this.router.url }
  );

  readonly isLoginPage = computed(() => this.currentUrl().split(/[?#]/)[0] === '/login');
  readonly currentPage = computed(() => {
    const path = this.currentUrl().split(/[?#]/)[0];
    for (const group of this.navigationGroups) {
      const item = group.items.find(item => item.path === path);
      if (item) return item.label;
    }
    return 'Panel general';
  });
  readonly userInitials = computed(() => {
    const name = this.auth.session()?.nombre?.trim() ?? '';
    return name ? name.split(/\s+/).slice(0, 2).map(part => part[0]).join('').toUpperCase() : 'AU';
  });

  canSee(roles?: readonly string[]): boolean {
    return !roles || roles.includes(this.auth.session()?.rol ?? '');
  }
  logout(): void { this.closeSidebar(); this.auth.logout(); }
  toggleSidebar(): void { this.sidebarOpen.update(value => !value); }
  closeSidebar(): void { this.sidebarOpen.set(false); }
}
