import { Routes } from '@angular/router';
import { DashboardPage } from './pages/dashboard.page';
import { ModulePage } from './pages/module.page';
import { LoginPage } from './pages/login.page';
import { authGuard } from './core/auth.guard';
import { roleGuard } from './core/role.guard';

export const routes: Routes = [
  { path: 'login', title: 'Iniciar sesión | Aula', component: LoginPage },
  { path: '', pathMatch: 'full', redirectTo: 'dashboard' },
  { path: 'dashboard', canActivate: [authGuard], title: 'Panel general | Aula', component: DashboardPage },
  { path: 'estudiantes', canActivate: [authGuard], title: 'Estudiantes | Aula', component: ModulePage, data: { title: 'Estudiantes', description: 'Consulta y administración de estudiantes.', icon: '◉' } },
  { path: 'grupos', canActivate: [authGuard], title: 'Grupos | Aula', component: ModulePage, data: { title: 'Grupos', description: 'Organización de grupos y secciones académicas.', icon: '▤' } },
  { path: 'materias', canActivate: [authGuard], title: 'Materias | Aula', component: ModulePage, data: { title: 'Materias', description: 'Catálogo y organización de asignaturas.', icon: '◇' } },
  { path: 'asignaciones', canActivate: [authGuard, roleGuard], title: 'Asignaciones | Aula', component: ModulePage, data: { roles: ['ADMIN', 'DOCENTE'], title: 'Asignaciones', description: 'Relación entre docentes, materias y grupos.', icon: '⇄' } },
  { path: 'asistencias', canActivate: [authGuard], title: 'Asistencias | Aula', component: ModulePage, data: { title: 'Asistencias', description: 'Registro y seguimiento de asistencias.', icon: '◷' } },
  { path: 'calificaciones', canActivate: [authGuard], title: 'Calificaciones | Aula', component: ModulePage, data: { title: 'Calificaciones', description: 'Gestión y consulta de notas académicas.', icon: '▥' } },
  { path: 'horarios', canActivate: [authGuard, roleGuard], title: 'Horarios | Aula', component: ModulePage, data: { roles: ['ADMIN', 'DOCENTE'], title: 'Horarios', description: 'Distribución de clases y sesiones.', icon: '▧' } },
  { path: 'usuarios', canActivate: [authGuard, roleGuard], title: 'Usuarios | Aula', component: ModulePage, data: { roles: ['ADMIN'], title: 'Usuarios', description: 'Administración de cuentas y roles.', icon: '♙' } },
  { path: 'talleres', canActivate: [authGuard], title: 'Talleres | Aula', component: ModulePage, data: { title: 'Talleres', description: 'Gestión de talleres y actividades complementarias.', icon: '✧' } },
  { path: 'incidencias', canActivate: [authGuard], title: 'Incidencias | Aula', component: ModulePage, data: { title: 'Incidencias', description: 'Registro y seguimiento de incidencias.', icon: '!' } },
  { path: '**', redirectTo: 'dashboard' }
];
