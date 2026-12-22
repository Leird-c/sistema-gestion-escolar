# Entrega del proyecto — Aula

## Descripción

Aula es una aplicación web de gestión escolar construida con un frontend Angular y una API Spring Boot autenticada con JWT. Emplea PostgreSQL para persistir los registros académicos.

## Arquitectura

```text
Navegador / Angular (localhost:4200)
      │
      └── solicitudes /api/** (proxy de desarrollo)
                 │
                 ▼
Spring Boot REST (localhost:8080)
      │ Seguridad JWT + controladores + servicios + repositorios JPA
      ▼
PostgreSQL (bd_escolar)
```

## Módulos y puntos de entrada de la API

| Módulo | Endpoint principal |
|---|---|
| Inicio de sesión | `POST /api/auth/login` |
| Resumen institucional | `GET /api/dashboard/resumen` |
| Estudiantes | `/api/estudiantes` |
| Grupos | `/api/grupos` |
| Materias | `/api/materias` |
| Asignaciones | `/api/docente-materias` |
| Asistencias | `/api/asistencias` |
| Calificaciones | `/api/calificaciones` |
| Horarios | `/api/horarios` |
| Usuarios | `/api/usuarios` |
| Talleres | `/api/talleres` |
| Incidencias | `/api/incidencias` |

No todas las rutas admiten PUT: por ejemplo, el backend actual de asignaciones e incidencias no dispone de un controlador PUT.

## Usuarios

- `ADMIN`: gestión administrativa y académica.
- `DOCENTE`: operaciones académicas según autorización del backend.
- `PADRE`: consulta; la API aún requiere controles de autorización por pertenencia del estudiante.

## Flujo de ramas

1. Los avances se realizan en `feature/frontend-angular`.
2. Se integran en `develop` mediante Pull Request y revisión.
3. Solo se lleva `develop` a `main` cuando se ha comprobado una versión aceptable para entregar.

## Estado de verificación

- Los archivos del frontend y los controladores correspondientes han sido revisados a nivel de estructura.
- **No se han ejecutado pruebas automatizadas ni pruebas de integración extremo a extremo** en esta entrega.
- La documentación de ejecución local permite efectuar una comprobación posterior sin crear usuarios ni contraseñas de demostración.

## Observaciones importantes antes de despliegue real

1. Rotar claves de base de datos y la clave JWT que estuvieron publicadas.
2. Revisar las consultas de datos asociadas al rol PADRE: el cliente filtra rutas, pero debe garantizarse la restricción también en el servidor.
3. Mantener `.env`, credenciales y artefactos de compilación fuera de Git; verificar manualmente los archivos ya rastreados en versiones anteriores.
4. No confundir una interfaz visual o un commit realizado con validación funcional del sistema.
