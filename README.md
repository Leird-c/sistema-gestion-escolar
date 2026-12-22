# Aula · Sistema de Gestión Escolar

Proyecto académico de gestión escolar con **Angular 22** como interfaz, **Spring Boot 4.1.2 / Java 21** como API REST y **PostgreSQL** como base de datos.

## Estructura

```text
sistema-gestion-escolar/
├── backend/            API REST (Spring Security, JWT, JPA)
├── frontend/           Aplicación Angular
├── database/           Respaldo bd_escolar.sql
└── docs/               Guía de entrega
```

## Requisitos

- Java 21 y PostgreSQL.
- Node.js compatible con Angular 22 y npm.
- Git y conexión local de PostgreSQL.

## Instalación local

1. Crea una base de datos PostgreSQL llamada **`bd_escolar`**. Si necesitas los datos de ejemplo disponibles en el repositorio, importa `database/bd_escolar.sql` con pgAdmin o `psql` en un entorno local confiable.
2. Configura la conexión en `backend/src/main/resources/application.properties` para tu entorno. **Nunca publiques contraseñas de base de datos ni secretos JWT**. Los valores publicados anteriormente en el historial deben cambiarse.
3. Inicia el backend, desde `backend/`:

   ```bash
   ./mvnw spring-boot:run
   ```

   En PowerShell de Windows usa `./mvnw.cmd spring-boot:run`.

4. En otra terminal, desde `frontend/`:

   ```bash
   npm ci
   npm start
   ```

5. Abre <http://localhost:4200/login> e inicia sesión con una cuenta **ya registrada** en la base de datos. Angular redirige las peticiones `/api/` a `http://localhost:8080` por medio de `frontend/proxy.conf.json`.

## Funcionalidades disponibles en el código

- Autenticación JWT y cierre de sesión.
- Interfaz y rutas con permisos visuales por rol: `ADMIN`, `DOCENTE` y `PADRE`.
- Dashboard conectado con `GET /api/dashboard/resumen`.
- Módulos de estudiantes, grupos, materias, asignaciones, asistencias, calificaciones, horarios, usuarios, talleres e incidencias.
- Formularios de registro y edición y operaciones de eliminación para las rutas que las soportan.

**Nota de alcance:** estos módulos están implementados en el código, pero no se ha verificado una ejecución integral de Angular + Spring Boot + PostgreSQL. No se deben presentar como pruebas superadas.

## Ramas de desarrollo

- `main`: versión estable / entrega.
- `develop`: integración de cambios.
- `feature/frontend-angular`: avances del frontend.

La integración recomendada es `feature/frontend-angular` → `develop` → `main` mediante Pull Requests.

## Seguridad y observaciones

- El endpoint `POST /api/auth/login` es público; `POST /api/auth/registro` requiere rol `ADMIN` tras el ajuste de seguridad.
- Los controles de Angular **no sustituyen** las restricciones de Spring Security.
- **Pendiente importante:** reforzar en backend las consultas para que un `PADRE` no pueda leer información académica de estudiantes ajenos a través de llamadas directas a la API.
- **Pendiente importante:** cambiar las credenciales y el secreto JWT previamente incorporados al repositorio público; borrar archivos actuales no elimina valores de versiones antiguas.
- Los formularios y paneles requieren que el backend y la base de datos respondan correctamente; la compilación y pruebas de integración no se certifican en esta entrega.

Consulta [docs/ENTREGA.md](docs/ENTREGA.md) para el resumen de entrega.
