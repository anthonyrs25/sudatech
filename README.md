# SudaTech

API REST para gestionar los pedidos de una tienda ficticia que vende el iPhone 18 Pro y el iPhone 18 Pro Max.

## Tecnologías
Kotlin · Spring Boot 4.1.2 · PostgreSQL 18 · Flyway · Gradle

## Cómo ejecutarlo
1. Crear en PostgreSQL dos bases vacías: `sudatech` y `sudatech_clientes`.
2. Configurar la variable de entorno `DB_PASSWORD` con la contraseña del usuario `postgres`.
3. Ejecutar `SudatechApplication`. Flyway crea las tablas y los datos iniciales.

La API queda disponible en `http://localhost:8081`.

## Endpoints
| Método | Ruta | Función |
|---|---|---|
| GET | `/api/productos` | Lista los productos y su stock |
| GET | `/api/pedidos` | Lista los pedidos |
| POST | `/api/pedidos` | Crea un pedido |
| PATCH | `/api/pedidos/{id}/enviar` | Marca el pedido como enviado y genera el código de verificación |
| PATCH | `/api/pedidos/{id}/recibir` | Marca el pedido como recibido si el código es correcto |

## Pruebas
Las colecciones de Postman con todas las pruebas están en la carpeta `Postman`.