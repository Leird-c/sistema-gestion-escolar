import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-dashboard-page',
  imports: [RouterLink],
  templateUrl: './dashboard.page.html'
})
export class DashboardPage {
  readonly fecha = new Intl.DateTimeFormat('es-PE', {
    day: 'numeric', month: 'long', year: 'numeric'
  }).format(new Date());

  // Datos ilustrativos hasta conectar el dashboard a Spring Boot.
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
    { label: 'Estudiantes', caption: 'Matrículas y datos', icon: '◉', path: '/estudiantes' },
    { label: 'Asistencias', caption: 'Control diario', icon: '◷', path: '/asistencias' },
    { label: 'Calificaciones', caption: 'Notas por bimestre', icon: '▥', path: '/calificaciones' },
    { label: 'Horarios', caption: 'Organización de clases', icon: '▧', path: '/horarios' }
  ];
}
