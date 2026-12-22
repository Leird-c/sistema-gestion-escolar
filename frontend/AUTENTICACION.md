# Inicio de sesión (Angular + Spring Boot)

Este commit implementa el login real contra `POST /api/auth/login`.
El backend responde con `{token, id, nombre, email, rol}`. No se incluyen credenciales de ejemplo.

## Ejecución local

1. Inicia PostgreSQL y el backend Spring Boot (habitualmente `localhost:8080`).
2. Desde `frontend`, ejecuta `npm install` si es necesario y luego `npm start`.
3. Abre `http://localhost:4200/login` e inicia sesión con una cuenta **existente**.

`npm start` usa `proxy.conf.json` para reenviar `/api/**` al backend. No hace falta agregar
`localhost:4200` al CORS del backend mientras se use este proxy local.

## Seguridad y límites

- Los tokens JWT se guardan en `sessionStorage` (solo esta pestaña), no las contraseñas.
- Un guard exige sesión para entrar a dashboard y a los módulos.
- Un interceptor añade `Authorization: Bearer ...` únicamente a las solicitudes `/api/**`.
- Los roles y permisos **siempre** deben comprobarse también desde Spring Security.
- El navegador puede leer `sessionStorage`; para producción se recomienda revisar la
  estrategia de sesión, XSS, HTTPS y la configuración del servidor.
- El endpoint de registro del backend aún requiere una revisión de seguridad, ya que
  actualmente es público. Este commit no modifica el backend.
- No se implementa aún el control visual fino por roles ni los CRUD de los módulos.
