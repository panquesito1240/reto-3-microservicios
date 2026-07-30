# NTT — Reto Técnico B: Ecosistema de Logística y Flota

Sistema de microservicios desarrollado con Spring Boot 3.x y Java 17, siguiendo Arquitectura Hexagonal (Puertos y Adaptadores).

## Servicios

| Servicio | Puerto | Descripción |
|---|---|---|
| **auth-service** | `8080` | Gestión de credenciales y tokens JWT |
| **fleet-service** | `8081` | Catálogo y estado de repartidores |
| **order-service** | `8082` | Gestión de órdenes de envío (Core Domain) |

## Arquitectura

Cada servicio sigue el patrón hexagonal con 4 módulos Maven:

```
{service}/
├── {service}-core/       # Dominio puro: model, business, port.in, port.out, constants
├── {service}-input/      # Adaptadores de entrada: controllers, dtos, request, mappers, exception
├── {service}-output/     # Adaptadores de salida: adapter, database/entity, database/repository, mappers
└── {service}-app/        # Ensamblaje: Application.java, config, resources/application.yml
```

## Prerequisitos

- Java 17+
- Maven 3.9+ (o usar el Maven local incluido en `apache-maven-3.9.6/`)
- Docker Desktop (para Kafka y PostgreSQL opcionales)

## Ejecución Rápida (Sin Docker — H2 en memoria)

### 1. Compilar todo el proyecto

Usando Maven local incluido en el repositorio:

```bash
# Auth Service
cd auth-service
..\apache-maven-3.9.6\bin\mvn clean install -DskipTests

# Fleet Service
cd ..\fleet-service
..\apache-maven-3.9.6\bin\mvn clean install -DskipTests

# Order Service
cd ..\order-service
..\apache-maven-3.9.6\bin\mvn clean install -DskipTests
```

### 2. Arrancar los servicios (en terminales separadas)

```bash
# Terminal 1: Auth Service (puerto 8080)
cd auth-service\auth-service-app
..\..\apache-maven-3.9.6\bin\mvn spring-boot:run

# Terminal 2: Fleet Service (puerto 8081)
cd fleet-service\fleet-service-app
..\..\apache-maven-3.9.6\bin\mvn spring-boot:run

# Terminal 3: Order Service (puerto 8082)
cd order-service\order-service-app
..\..\apache-maven-3.9.6\bin\mvn spring-boot:run
```

> **Nota:** Sin Kafka levantado, el Order Service igualmente arranca pero la publicación de eventos fallará silenciosamente. Para el flujo completo, usa Docker Compose.

## Ejecución con Docker Compose (Flujo Completo)

```bash
# Desde la raíz del proyecto
docker-compose up -d
```

Esto levanta: PostgreSQL, Zookeeper, Kafka y los 3 microservicios.

Para ver logs:
```bash
docker-compose logs -f order-service
```

## Ejecutar Pruebas Unitarias

```bash
# Desde la raíz de cada servicio
cd auth-service && ..\apache-maven-3.9.6\bin\mvn test
cd fleet-service && ..\apache-maven-3.9.6\bin\mvn test
cd order-service && ..\apache-maven-3.9.6\bin\mvn test
```

## Documentación de la API (Swagger)

Una vez levantados los servicios, accede a:

| Servicio | Swagger UI |
|---|---|
| Auth Service | http://localhost:8080/swagger-ui.html |
| Fleet Service | http://localhost:8081/swagger-ui.html |
| Order Service | http://localhost:8082/swagger-ui.html |

## Flujo Principal de Prueba

### 1. Obtener Token JWT
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "password"}'
```

### 2. Registrar un Repartidor en Fleet Service
```bash
curl -X POST http://localhost:8081/api/fleet \
  -H "Content-Type: application/json" \
  -d '{"name": "Juan Pérez"}'
```

### 3. Verificar Disponibilidad
```bash
curl -H "Authorization: Bearer <TU_TOKEN>" http://localhost:8081/api/fleet/available
# Responde: {"success":true,"message":"Operación exitosa","data":true}
```

### 4. Crear una Orden
```bash
curl -X POST http://localhost:8082/api/orders \
  -H "Authorization: Bearer <TU_TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"origin": "Lima", "destination": "Miraflores", "customer": "María García"}'
# Responde 201 Created con ApiResponse y data de la orden
```

### 5. Cancelar una Orden (Soft Delete)
```bash
curl -X DELETE -H "Authorization: Bearer <TU_TOKEN>" http://localhost:8082/api/orders/{uuid}
# El registro no se elimina, su estado cambia a CANCELLED
```

## Endpoints por Servicio

### Auth Service (puerto 8080)
| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/auth/login` | Login, retorna JWT |
| GET | `/api/auth/validate?token=...` | Valida si un token es válido |

### Fleet Service (puerto 8081)
| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/fleet` | Registrar nuevo repartidor |
| GET | `/api/fleet` | Listar todos los repartidores y su estado |
| GET | `/api/fleet/available` | Verificar disponibilidad |

### Order Service (puerto 8082)
| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/orders` | Crear orden (verifica flota síncronamente) |
| GET | `/api/orders` | Listar todas las órdenes |
| GET | `/api/orders/{id}` | Obtener orden por ID (UUID) |
| DELETE | `/api/orders/{id}` | Cancelar orden (soft delete) |

## Usuarios en Memoria (Auth Service)

| Usuario | Contraseña | Rol |
|---|---|---|
| admin | password | ADMIN |
| user | password | USER |

## Consolas H2 (Desarrollo)

| Servicio | URL |
|---|---|
| Fleet Service | http://localhost:8081/h2-console (JDBC: `jdbc:h2:mem:fleetdb`) |
| Order Service | http://localhost:8082/h2-console (JDBC: `jdbc:h2:mem:orderdb`) |

## Estructura de Respuestas de Error (ApiResponse)

Todas las APIs (exitosas o fallidas) devuelven ahora el mismo envoltorio estándar:

```json
{
  "success": false,
  "message": "Mensaje detallado del error de validación o lógica de negocio",
  "data": null
}
```

## Documentación de Decisiones Arquitectónicas

Ver [ADR.md](./ADR.md) para las justificaciones de:
- Arquitectura Hexagonal
- H2 en memoria para local
- Apache Kafka como broker
- OpenFeign para comunicación síncrona
- UUIDs como identificadores
- Soft Delete para órdenes canceladas
- ApiResponse Global Wrapper
- Filtro JWT de Seguridad Descentralizado
