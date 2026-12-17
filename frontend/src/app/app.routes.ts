import { Routes } from '@angular/router';
import { DashboardPage } from './pages/dashboard.page';
import { ModulePage } from './pages/module.page';
import { LoginPage } from './pages/login.page';

export const routes: Routes = [
  { path: 'login', title: 'Iniciar sesión | Aula', component: LoginPage },
  { path: '', pathMatch: 'full', redirectTo: 'dashboard' },
  { path: 'dashboard', title: 'Panel general | Aula', component: DashboardPage },
  { path: 'estudiantes', title: 'Estudiantes | Aula', component: ModulePage, data: { title: 'Estudiantes', description: 'Consulta y administración de estudiantes.', icon: '◉' } },
  { path: 'grupos', title: 'Grupos | Aula', component: ModulePage, data: { title: 'Grupos', description: 'Organización de grupos y secciones académicas.', icon: '▤' } },
  { path: 'materias', title: 'Materias | Aula', component: ModulePage, data: { title: 'Materias', description: 'Catálogo y organización de asignaturas.', icon: '◇' } },
  { path: 'asignaciones', title: 'Asignaciones | Aula', component: ModulePage, data: { title: 'Asignaciones', description: 'Relación entre docentes, materias y grupos.', icon: '⇄' } },
  { path: 'asistencias', title: 'Asistencias | Aula', component: ModulePage, data: { title: 'Asistencias', description: 'Registro y seguimiento de asistencias.', icon: '◷' } },
  { path: 'calificaciones', title: 'Calificaciones | Aula', component: ModulePage, data: { title: 'Calificaciones', description: 'Gestión y consulta de notas académicas.', icon: '▥' } },
  { path: 'horarios', title: 'Horarios | Aula', component: ModulePage, data: { title: 'Horarios', description: 'Distribución de clases y sesiones.', icon: '▧' } },
  { path: 'usuarios', title: 'Usuarios | Aula', component: ModulePage, data: { title: 'Usuarios', description: 'Administración de cuentas y roles.', icon: '♙' } },
  { path: 'talleres', title: 'Talleres | Aula', component: ModulePage, data: { title: 'Talleres', description: 'Gestión de talleres y actividades complementarias.', icon: '✧' } },
  { path: 'incidencias', title: 'Incidencias | Aula', component: ModulePage, data: { title: 'Incidencias', description: 'Registro y seguimiento de incidencias.', icon: '!' } },
  { path: '**', redirectTo: 'dashboard' }
];
