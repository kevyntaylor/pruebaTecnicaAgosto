# E-commerce Backend (Spring Boot + Redis)

Backend del challenge: Spring Boot 3 + Redis como base de datos en caché.

## Requisitos
- Java 21
- Redis 7+
- Maven 3.9+

## Configuración
Variables relevantes en `src/main/resources/application.yml`:
- `spring.data.redis.host`, `spring.data.redis.port`
- `security.jwt.secret`, `security.jwt.expiration`
- Ventana de promociones en `promo.window.start/end`

## Endpoints
- `POST /auth/register` — Registra usuario (email, password, role opcional: ADMIN/USER)
- `POST /auth/login` — Devuelve JWT
- `GET /products` / `POST /products` / `PUT /products/{id}` / `DELETE /products/{id}`
- `GET /products/search?q=&category=&active=&minPrice=&maxPrice=`
- `GET /orders` / `POST /orders` — Crea orden normal
- `POST /orders/random?n=3` — Crea orden aleatoria (+descuentos si está en ventana)
- `GET /reports` — Productos activos, top 5 más vendidos, top 5 clientes
- `GET /users` CRUD de usuarios (ADMIN), `GET /users/me` (autenticado)
- `GET /actuator/health`

> Todas excepto `/auth/**` y `/actuator/health` requieren `Authorization: Bearer <token>`.

## Ejecutar
```bash
# Levantar Redis localmente (ejemplo Docker)
docker run -p 6379:6379 -d redis:7-alpine

# Ejecutar aplicación
mvn spring-boot:run
```

## Docker Compose
```bash
docker compose up --build -d
```

## Pruebas
```bash
mvn -q -DskipTests=false test
```
