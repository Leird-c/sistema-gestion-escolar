export type InputKind = 'text' | 'email' | 'password' | 'number' | 'date' | 'time' | 'textarea' | 'select' | 'checkbox' | 'relation';
export interface FieldDef {
  key: string; label: string; kind: InputKind;
  required?: boolean; choices?: readonly string[]; reference?: string; roleFilter?: string;
  min?: number; max?: number;
}
export interface ModuleDef {
  key: string; title: string; description: string; endpoint: string;
  fields: readonly FieldDef[]; columns: readonly string[];
  writeRoles: readonly string[]; allowEdit?: boolean;
}
const admin = ['ADMIN'];
const academia = ['ADMIN', 'DOCENTE'];
const field = (key: string, label: string, kind: InputKind = 'text', required = true): FieldDef => ({key, label, kind, required});
const ref = (key: string, label: string, reference: string, required = true, roleFilter?: string): FieldDef =>
  ({key, label, kind: 'relation', reference, required, roleFilter});
const options = (key: string, label: string, choices: readonly string[]): FieldDef =>
  ({key, label, kind: 'select', choices, required: true});

export const MODULES: Record<string, ModuleDef> = {
  estudiantes: {
    key: 'estudiantes', title: 'Estudiantes', description: 'Matrículas y datos de estudiantes.', endpoint: '/api/estudiantes',
    columns: ['nombre','apellido','dni','grupo','padre'], writeRoles: admin,
    fields: [field('nombre','Nombre'),field('apellido','Apellidos'),field('dni','DNI'),field('fechaNacimiento','Fecha de nacimiento','date',false),ref('grupo','Grupo','grupos'),ref('padre','Padre / madre','usuarios',false,'PADRE')]
  },
  grupos: {
    key: 'grupos', title: 'Grupos', description: 'Secciones y años lectivos.', endpoint: '/api/grupos',
    columns: ['nombre','nivel','anioLectivo'], writeRoles: admin,
    fields: [field('nombre','Sección'),options('nivel','Nivel',['INICIAL','PRIMARIA','SECUNDARIA']),field('anioLectivo','Año lectivo','number')]
  },
  materias: {
    key: 'materias', title: 'Materias', description: 'Asignaturas que ofrece la institución.', endpoint: '/api/materias',
    columns: ['nombre','descripcion'], writeRoles: admin,
    fields: [field('nombre','Nombre'),field('descripcion','Descripción','textarea',false)]
  },
  asignaciones: {
    key: 'asignaciones', title: 'Asignaciones', description: 'Docentes por materia y grupo.', endpoint: '/api/docente-materias',
    columns: ['docente','materia','grupo'], writeRoles: admin, allowEdit: false,
    fields: [ref('docente','Docente','usuarios',true,'DOCENTE'),ref('materia','Materia','materias'),ref('grupo','Grupo','grupos')]
  },
  asistencias: {
    key: 'asistencias', title: 'Asistencias', description: 'Registro diario de asistencia.', endpoint: '/api/asistencias',
    columns: ['estudiante','fecha','estado','observacion'], writeRoles: academia,
    fields: [ref('estudiante','Estudiante','estudiantes'),field('fecha','Fecha','date'),options('estado','Estado',['PRESENTE','FALTA','TARDANZA','JUSTIFICADO']),field('observacion','Observación','textarea',false)]
  },
  calificaciones: {
    key: 'calificaciones', title: 'Calificaciones', description: 'Notas de estudiantes por bimestre.', endpoint: '/api/calificaciones',
    columns: ['estudiante','materia','bimestre','nota'], writeRoles: academia,
    fields: [ref('estudiante','Estudiante','estudiantes'),ref('materia','Materia','materias'),field('bimestre','Bimestre','number'),field('nota','Nota','number'),field('observacion','Observación','textarea',false)]
  },
  horarios: {
    key: 'horarios', title: 'Horarios', description: 'Sesiones, docentes y aulas.', endpoint: '/api/horarios',
    columns: ['docenteMateria','diaSemana','horaInicio','horaFin','aula'], writeRoles: admin,
    fields: [ref('docenteMateria','Asignación','docente-materias'),options('diaSemana','Día',['LUNES','MARTES','MIERCOLES','JUEVES','VIERNES','SABADO']),field('horaInicio','Hora inicio','time'),field('horaFin','Hora fin','time'),field('aula','Aula','text',false)]
  },
  usuarios: {
    key: 'usuarios', title: 'Usuarios', description: 'Cuentas y perfiles del sistema.', endpoint: '/api/usuarios',
    columns: ['nombre','email','rol','activo'], writeRoles: admin,
    fields: [field('nombre','Nombre'),field('email','Correo electrónico','email'),field('password','Contraseña','password',false),options('rol','Rol',['ADMIN','DOCENTE','PADRE']),field('activo','Activo','checkbox',false)]
  },
  talleres: {
    key: 'talleres', title: 'Talleres', description: 'Actividades complementarias.', endpoint: '/api/talleres',
    columns: ['nombre','descripcion','horario','cupos','docente'], writeRoles: admin,
    fields: [field('nombre','Nombre'),field('descripcion','Descripción','textarea',false),field('horario','Horario','text',false),field('cupos','Cupos','number',false),ref('docente','Docente','usuarios',false,'DOCENTE')]
  },
  incidencias: {
    key: 'incidencias', title: 'Incidencias', description: 'Registros de convivencia escolar.', endpoint: '/api/incidencias',
    columns: ['estudiante','docente','fecha','tipo','descripcion'], writeRoles: academia, allowEdit: false,
    fields: [ref('estudiante','Estudiante','estudiantes'),ref('docente','Docente','usuarios',false,'DOCENTE'),field('fecha','Fecha','date'),options('tipo','Tipo',['LEVE','GRAVE','MUY_GRAVE']),field('descripcion','Descripción','textarea')]
  }
};
