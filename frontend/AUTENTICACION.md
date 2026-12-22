# Autenticación y permisos de Aula

## Inicio de sesión

- Angular envía `POST /api/auth/login` con `{ "email": "...", "password": "..." }`.
- Spring Boot devuelve `{ token, id, nombre, email, rol }`.
- El frontend guarda la sesión en `sessionStorage`, comprueba la caducidad del token y adjunta `Authorization: Bearer ...` a solicitudes `/api/**`.
- Las rutas del panel requieren sesión activa; algunas también tienen restricciones por rol en Angular.
- El backend debe ser la autoridad final sobre qué acciones permite a cada usuario.

## Ejecución local

1. Iniciar PostgreSQL y Spring Boot, normalmente en `http://localhost:8080`.
2. Ejecutar `npm ci && npm start` en `frontend/`.
3. Abrir `http://localhost:4200/login`.

`npm start` utiliza el proxy `frontend/proxy.conf.json` para `/api/**`, sin cambiar el CORS del backend.

## Registro de usuarios

El ajuste de seguridad del backend restringe `POST /api/auth/registro` a `ADMIN`. El inicio de sesión sigue siendo público. Para la primera cuenta administrativa debe utilizarse un procedimiento de inicialización de base de datos controlado por el equipo, no un registro público con selección arbitraria del rol.

## Limitaciones de seguridad

- El JWT en `sessionStorage` es accesible desde JavaScript; revisar protección ante XSS y HTTPS antes de producción.
- Las reglas de interfaz no impiden llamadas directas a la API.
- Las consultas de estudiantes, notas, asistencias e incidencias requieren comprobar en el backend que un PADRE solo pueda consultar los datos de sus propios hijos.
- Cambiar cualquier secreto que haya aparecido en el historial público de Git.
