import { Component, signal } from '@angular/core';

@Component({
  selector: 'app-root',
  imports: [],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  readonly sidebarOpen = signal(false);
  readonly fecha = new Intl.DateTimeFormat('es-PE', {
    day: 'numeric', month: 'long', year: 'numeric'
  }).format(new Date());

  readonly navigationGroups = [
    { title: 'GENERAL', items: [
      { label: 'Panel general', icon: '▦', active: true }
    ] },
    { title: 'GESTIÓN ACADÉMICA', items: [
      { label: 'Estudiantes', icon: '◉', active: false },
      { label: 'Grupos', icon: '▤', active: false },
      { label: 'Materias', icon: '◇', active: false },
      { label: 'Asignaciones', icon: '⇄', active: false },
      { label: 'Asistencias', icon: '◷', active: false },
      { label: 'Calificaciones', icon: '▥', active: false },
      { label: 'Horarios', icon: '▧', active: false }
    ] },
    { title: 'ADMINISTRACIÓN', items: [
      { label: 'Usuarios', icon: '♙', active: false },
      { label: 'Talleres', icon: '✧', active: false },
      { label: 'Incidencias', icon: '!', active: false }
    ] }
  ];

  readonly metrics = [
    { label: 'Estudiantes', value: '128', icon: '◉', color: 'green', detail: 'Matrículas activas' },
    { label: 'Docentes', value: '14', icon: '♙', color: 'blue', detail: 'Personal académico' },
    { label: 'Grupos', value: '8', icon: '▤', color: 'gold', detail: 'Secciones registradas' },
    { label: 'Materias', value: '12', icon: '◇', color: 'rose', detail: 'Asignaturas activas' }
  ];

  readonly recentActivity = [
    { initial: 'M', action: 'Registro de asistencia', detail: 'Matemática · 5.º A', time: '08:15', tone: 'green' },
    { initial: 'J', action: 'Nueva calificación', detail: 'Comunicación · 4.º B', time: '09:20', tone: 'blue' },
    { initial: 'A', action: 'Estudiante matriculado', detail: 'Sección 3.º A', time: '10:05', tone: 'gold' }
  ];

  readonly quickLinks = [
    { label: 'Estudiantes', caption: 'Matrículas y datos', icon: '◉' },
    { label: 'Asistencias', caption: 'Control diario', icon: '◷' },
    { label: 'Calificaciones', caption: 'Notas por bimestre', icon: '▥' },
    { label: 'Horarios', caption: 'Organización de clases', icon: '▧' }
  ];

  toggleSidebar(): void { this.sidebarOpen.update(value => !value); }
  closeSidebar(): void { this.sidebarOpen.set(false); }
}
