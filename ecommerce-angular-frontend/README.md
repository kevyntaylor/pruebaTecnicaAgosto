# Frontend Angular (componentes con HTML y CSS separados)

- Angular 17 (standalone)
- Componentes con `templateUrl` y `styleUrls` (sin HTML/CSS embebidos en el .ts)
- Proxy de desarrollo a `/api` → `http://localhost:8080`

## Requisitos
- Node 20 LTS (recomendado)
- Angular CLI 17 (`npm i -g @angular/cli` si quieres ejecutar `ng` globalmente; o usa `npx ng`)

## Ejecutar
```bash
npm install
npx ng serve
```
La app abre en `http://localhost:4200` y enruta `/api` al backend vía `proxy.conf.json`.

## Estructura principal
- `src/app/auth/login.*` — login
- `src/app/dashboard/dashboard.*` — panel
- `src/app/products/products.*` — CRUD + búsqueda
- `src/app/orders/orders.*` — creación/listado, incluye "pedido aleatorio"
- `src/app/reports/reports.*` — activos, top 5 vendidos, top 5 clientes
- `src/app/users/users.*` — CRUD usuarios
