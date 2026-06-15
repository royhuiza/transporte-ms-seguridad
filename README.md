# Sistema de Transporte con Seguridad JWT - Microservicio Reserva

Proyecto Maven multi-módulo listo para abrir en IntelliJ IDEA. Implementa la arquitectura solicitada:

- `ms-lib-config-server` → Configuración centralizada con Spring Cloud Config.
- `ms-lib-registry-server` → Registro y descubrimiento de servicios con Eureka.
- `ms-lib-api-gateway` → Gateway con validación JWT, login, rate limiting, logging e IP whitelist opcional.
- `ms-cliente` → Microservicio referencial de clientes. No tiene CRUD; solo valida y devuelve datos para `ms-reserva`.
- `ms-programacion` → Microservicio referencial de programaciones. No tiene CRUD; solo valida y devuelve datos para `ms-reserva`.
- `ms-destino` → Microservicio referencial de destinos. No tiene CRUD; solo valida y devuelve datos para `ms-reserva`.
- `ms-reserva` → Microservicio de reservas con Spring Boot, Spring Data JPA, PostgreSQL, Swagger, seguridad JWT/RBAC y llamadas Feign a cliente/programación/destino.

## Requisitos

- Java 17.
- IntelliJ IDEA.
- Maven 3.9+.
- PostgreSQL 14+ o Docker Desktop.

## Puertos

| Servicio | Puerto | URL |
|---|---:|---|
| Config Server | 8888 | http://localhost:8888 |
| Eureka Server | 8761 | http://localhost:8761 |
| API Gateway | 8080 | http://localhost:8080 |
| ms-cliente | 8081 | http://localhost:8081 |
| ms-programacion | 8082 | http://localhost:8082 |
| ms-destino | 8083 | http://localhost:8083 |
| ms-reserva | 8084 | http://localhost:8084 |

## Base de datos

Crear la base de datos en PostgreSQL:

```sql
CREATE DATABASE db_reserva;
```

Usuario por defecto configurado:

```text
user: postgres
password: postgres
```

Puedes cambiarlo en:

```text
config-repo/ms-reserva.yml
ms-reserva/src/main/resources/application.yml
```

## Cómo ejecutar en IntelliJ IDEA

1. Descomprime el proyecto.
2. Abre IntelliJ IDEA.
3. Selecciona **Open** y elige la carpeta `transporte-ms-seguridad`.
4. Espera que IntelliJ descargue las dependencias Maven.
5. Verifica que el SDK del proyecto sea **Java 17**.
6. Ejecuta los módulos en este orden:

```text
1. ConfigServerApplication
2. RegistryServerApplication
3. GatewayApplication
4. ClienteApplication
5. ProgramacionApplication
6. DestinoApplication
7. ReservaApplication
```

## Usuarios de prueba

| Usuario | Contraseña | Roles |
|---|---|---|
| admin | admin123 | ADMIN, OPERADOR, CLIENTE |
| operador | operador123 | OPERADOR |
| cliente | cliente123 | CLIENTE |

## Flujo de prueba

1. Obtener token:

```http
POST http://localhost:8080/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

2. Copia el valor de `accessToken`.
3. Consulta reservas por Gateway:

```http
GET http://localhost:8080/api/reservas
Authorization: Bearer TU_TOKEN
```

## Endpoints principales

Todas las rutas protegidas se consumen por Gateway en `http://localhost:8080`.

| Método | Endpoint | Rol permitido |
|---|---|---|
| GET | `/api/reservas` | ADMIN, OPERADOR |
| GET | `/api/reservas/{nroReser}` | ADMIN, OPERADOR, CLIENTE |
| GET | `/api/reservas/{nroReser}/detalle` | ADMIN, OPERADOR, CLIENTE |
| GET | `/api/reservas/cliente/{codCli}` | ADMIN, OPERADOR, CLIENTE |
| GET | `/api/reservas/programacion/{idProg}` | ADMIN, OPERADOR |
| GET | `/api/reservas/destino/{codDest}` | ADMIN, OPERADOR |
| POST | `/api/reservas` | ADMIN, OPERADOR, CLIENTE |
| PUT | `/api/reservas/{nroReser}` | ADMIN, OPERADOR |
| DELETE | `/api/reservas/{nroReser}` | ADMIN |

## Swagger

Microservicio directo:

```text
http://localhost:8084/swagger-ui.html
```

En Swagger presiona **Authorize** y pega:

```text
Bearer TU_TOKEN
```

## Ejecución con Docker Compose

Desde la raíz del proyecto:

```bash
docker compose up --build
```

Luego abre:

```text
Eureka: http://localhost:8761
Gateway: http://localhost:8080
```

## Seguridad implementada

- Autenticación con JWT firmado con HS256.
- Validación del token en Gateway y en `ms-reserva`.
- RBAC con roles `ADMIN`, `OPERADOR` y `CLIENTE`.
- Gateway como entrada principal para `/api/**`.
- Protección contra acceso directo al microservicio mediante validación JWT interna.
- Rate limiting en memoria por IP.
- Logging de solicitudes y respuestas en Gateway.
- IP whitelist opcional, desactivada por defecto.
- Swagger con esquema Bearer JWT.

## Modelo de datos de reserva

Tabla: `reserva`

| Campo | Tipo | Regla |
|---|---|---|
| `nro_reser` | CHAR(8) | PK |
| `fecha_reser` | DATE | obligatorio, hoy o futuro |
| `hora_reser` | TIME | obligatorio |
| `cod_cli` | CHAR(5) | referencia lógica a CLIENTE |
| `id_prog` | INTEGER | referencia lógica a PROGRAMACION |
| `cod_dest` | CHAR(4) | referencia lógica a DESTINO |

Las referencias son lógicas porque cada microservicio debe tener su propia base de datos.


## Microservicios referenciales agregados

Estos microservicios no implementan CRUD. Solo tienen endpoints `GET` de validación para que `ms-reserva` los llame mediante OpenFeign.

| Microservicio | Endpoint interno | Uso desde ms-reserva |
|---|---|---|
| ms-cliente | `GET /api/clientes/{codCli}/validar` | Verifica que el cliente exista y esté activo. |
| ms-programacion | `GET /api/programaciones/{idProg}/validar` | Verifica que la programación exista, esté disponible y tenga asientos. |
| ms-destino | `GET /api/destinos/{codDest}/validar` | Verifica que el destino exista y esté activo. |

Cuando creas o actualizas una reserva, `ms-reserva` valida automáticamente:

```text
codCli  -> ms-cliente
idProg  -> ms-programacion
codDest -> ms-destino
```

Además, se agregó este endpoint para demostrar la llamada entre microservicios:

```http
GET http://localhost:8080/api/reservas/R0000001/detalle
Authorization: Bearer TU_TOKEN
```

Este endpoint devuelve la reserva junto con los datos consultados en `ms-cliente`, `ms-programacion` y `ms-destino`.
