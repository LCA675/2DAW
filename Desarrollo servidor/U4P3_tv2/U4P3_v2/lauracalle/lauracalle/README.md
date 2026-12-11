# Casetas y reseñas de la Feria de Sevilla — Fase 2

Laura Calle Anguita — 2º DAW

Aplicación Spring Boot + MariaDB de una sola página para gestionar casetas y sus reseñas (alta, edición, filtros, paginación, publicar/ocultar y borrado).

## Modelo

```
Usuario 1 ── N Resena N ── 1 Caseta 1 ── N Direccion
```

- `Resena`: mensaje, estrellas, fecha y estado (`PENDIENTE` / `PUBLICADA` / `OCULTA`).
- `Direccion`: una caseta puede ocupar varios números. La combinación calle + número es única.
- Caseta → Reseña no tiene borrado en cascada: si una caseta tiene reseñas, no se puede borrar y devuelve **409**.

## Arrancar

1. Tener MariaDB arrancado. La base de datos `Feria` se crea sola (`createDatabaseIfNotExist`) y las tablas las crea Hibernate (`ddl-auto=update`).
2. Poner la contraseña de root en la variable de entorno `DB_PASSWORD`. Si hace falta, se pueden cambiar también `DB_URL` y `DB_USERNAME`.
3. `./mvnw spring-boot:run` y abrir http://localhost:8080/

Al arrancar con la BD vacía, `CargaDatosIniciales` mete 6 usuarios, 5 casetas y 24 reseñas. Una de las casetas, "La Recién Llegada", no tiene reseñas para poder probar el borrado.

## Rutas

| Método | Ruta | Qué hace |
|---|---|---|
| GET | `/` | Página principal (filtros `texto`, `idCaseta`, `estado` y paginación) |
| POST | `/resenas` | Nueva reseña |
| GET/POST | `/resenas/{id}/editar` | Editar reseña (404 si no existe) |
| POST | `/resenas/{id}/estado` | Publicar / ocultar |
| POST | `/resenas/{id}/borrar` | Borrar reseña |
| POST | `/casetas` | Nueva caseta |
| POST | `/casetas/{id}/borrar` | Borrar caseta (409 si tiene reseñas) |

## Capas

`controlador` → `servicio` → `repositorio` → `modelo`, con `dto` para formularios y listados y `excepcion` (`@ControllerAdvice`) para las vistas 404 y 409.

Los listados usan `SELECT new ...Dto(...)` con `JOIN`. Así cada página sale en una sola consulta más su `COUNT`, sin N+1.

## Casos comprobados

| Caso | Esperado | OK |
|---|---|---|
| Arrancar con BD vacía y reiniciar | Se crean tablas y datos, sin duplicar | [ ] |
| Paginar y ordenar | Se mantienen los filtros | [ ] |
| Reseña con errores | Mensajes y datos conservados | [ ] |
| Editar / publicar / ocultar | Cambia en la BD | [ ] |
| `GET /resenas/9999/editar` | 404 | [ ] |
| Borrar caseta vacía / con reseñas | 302 / 409 | [ ] |
| Consola SQL al listar | 1 SELECT + 1 COUNT | [ ] |
| `<script>alert(1)</script>` en un mensaje | Se ve como texto | [ ] |
