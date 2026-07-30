# ADR: Ecosystem Logistics — Decisiones Arquitectónicas

## ADR-001: Arquitectura Hexagonal (Puertos y Adaptadores)

**Estado:** Aceptado  
**Fecha:** 2026-07-22

### Contexto
Se requería construir un sistema de microservicios que sea testeable, mantenible y que desacople la lógica de negocio de las tecnologías externas (Spring, JPA, Kafka).

### Decisión
Adoptamos la Arquitectura Hexagonal (Ports & Adapters) de Alistair Cockburn para el Order Service (core domain) y Fleet Service, con los siguientes niveles:
- **`core`**: Dominio puro (model, business, port.in, port.out, constants). Sin dependencias de frameworks.
- **`input`**: Adaptadores de entrada (REST Controllers, Kafka Consumers). Pueden usar Spring.
- **`output`**: Adaptadores de salida (JPA, Feign, Kafka Producers). Pueden usar Spring.
- **`app`**: Ensamblaje (Spring Boot Application, configuraciones de beans).

### Consecuencias
✅ La lógica de negocio puede probarse sin levantar Spring (JUnit puro + Mockito).  
✅ Cambiar la base de datos o el broker solo requiere modificar la capa `output`.  
⚠️ Genera más archivos que una arquitectura tradicional en capas.

---

## ADR-002: H2 en Memoria para Entorno Local

**Estado:** Aceptado  
**Fecha:** 2026-07-22

### Contexto
El reto requiere una base de datos aislada por microservicio (Database-per-Service). En producción se usaría PostgreSQL, pero para simplificar el entorno de desarrollo local se necesita algo sin instalación.

### Decisión
Usar **H2 en memoria** (`jdbc:h2:mem:`) con el perfil por defecto para desarrollo y testing. Cada servicio tiene su propia instancia H2 completamente aislada:
- `auth-service` → `authdb` (no requiere persistencia, usuarios en memoria)
- `fleet-service` → `fleetdb`
- `order-service` → `orderdb`

El `docker-compose.yml` incluye PostgreSQL como opción para perfiles de producción.

### Consecuencias
✅ Arranque inmediato sin dependencias externas.  
✅ Cada test/run empieza con esquema limpio (`create-drop`).  
⚠️ Los datos no persisten entre reinicios. Para producción, cambiar a PostgreSQL con `ddl-auto: validate`.

---

## ADR-003: Apache Kafka como Broker de Mensajería

**Estado:** Aceptado  
**Fecha:** 2026-07-22

### Contexto
Se requería comunicación asíncrona entre Order Service y Fleet Service para actualizar el estado del repartidor tras la aceptación de una orden, sin acoplar síncronamente los dos servicios.

### Decisión
Usar **Apache Kafka** con el tópico `order.assigned` porque:
1. Es el estándar de la industria para arquitecturas event-driven en microservicios.
2. Provee durabilidad de mensajes (los eventos no se pierden si Fleet Service está caído).
3. El equipo y el stack de Spring Boot tienen soporte nativo excelente (`spring-kafka`).

RabbitMQ fue descartado porque Kafka ofrece mejor retención de eventos y es más adecuado para sistemas de auditoría.

Para desarrollo local, Kafka se levanta via `docker-compose.yml` junto con Zookeeper.

### Consecuencias
✅ Desacoplamiento total entre Order y Fleet para la sincronización de estados.  
✅ Posibilidad de replay de eventos para auditoría.  
⚠️ Requiere Docker para entorno local (Zookeeper + Kafka).

---

## ADR-004: OpenFeign para Comunicación Síncrona

**Estado:** Aceptado  
**Fecha:** 2026-07-22

### Contexto
Al crear una orden, el Order Service necesita consultar síncronamente al Fleet Service si hay repartidores disponibles antes de aceptar la solicitud.

### Decisión
Usar **Spring Cloud OpenFeign** porque:
1. Permite definir clientes HTTP como interfaces Java, lo que resulta en código limpio y declarativo.
2. Se integra nativamente con Spring Boot y con el ecosistema de Spring Cloud (load balancing, circuit breakers).
3. El reto lo recomienda explícitamente sobre `RestTemplate`.

### Consecuencias
✅ Código de cliente HTTP mínimo y expresivo.  
✅ Fácilmente mockeable en pruebas (`@MockBean` del `FleetClient`).  
⚠️ Acoplamiento temporal: si Fleet Service no responde, la creación de orden falla (comportamiento deseado por diseño del reto).

---

## ADR-005: UUIDs como Identificadores de Entidades

**Estado:** Aceptado  
**Fecha:** 2026-07-22

### Contexto
El reto recomienda el uso de UUIDs como identificadores principales de las entidades para garantizar trazabilidad y unicidad global entre microservicios.

### Decisión
Usar `UUID` con `@GeneratedValue(strategy = GenerationType.UUID)` en todas las entidades JPA.

### Consecuencias
✅ IDs únicos globalmente, seguros para exponer en APIs públicas.  
✅ No hay dependencia de secuencias auto-incrementales de la base de datos.  
⚠️ Queries ligeramente más lentas comparado con enteros secuenciales (aceptable en este contexto).

---

## ADR-006: Soft Delete para Órdenes Canceladas

**Estado:** Aceptado  
**Fecha:** 2026-07-22

### Contexto
El reto exige mantener un historial íntegro de operaciones incluso cuando un envío es cancelado. No se deben ejecutar sentencias `DELETE` físicas.

### Decisión
Implementar **Soft Delete** mediante un campo `cancelledAt` (timestamp) y el estado `CANCELLED` en el enum `OrderStatus`. El endpoint `DELETE /api/orders/{id}` no elimina el registro, sino que actualiza su estado.

### Consecuencias
✅ Historial completo auditabe en base de datos.  
✅ Posibilidad de recuperar órdenes canceladas si fuera necesario.  
⚠️ Las queries deben filtrar por estado para no mostrar canceladas en listados activos.


---

## ADR-007: Estandarizaci�n de Respuestas con ResponseBodyAdvice

**Estado:** Aceptado
**Fecha:** 2026-07-27

### Contexto
Se requer�a que todas las respuestas de las APIs siguieran un formato JSON est�ndar (success, message, data) sin ensuciar los controladores (Input Ports) con l�gica de envoltura repetitiva.

### Decisi�n
Usar @RestControllerAdvice y ResponseBodyAdvice en Spring para interceptar el payload antes de enviarlo al cliente y envolverlo autom�ticamente en una clase gen�rica ApiResponse<T>.

### Consecuencias
? C�digo de los controladores limpio y 100% enfocado en negocio.
? Garantiza consistencia en todos los endpoints.
?? Los clientes HTTP internos (ej. Feign) deben actualizarse para desenvolver la respuesta est�ndar.

---

## ADR-008: Seguridad Descentralizada con Filtros JWT

**Estado:** Aceptado
**Fecha:** 2026-07-27

### Contexto
Se necesitaba proteger los endpoints de Fleet y Order Service con el JWT generado por el Auth Service, pero sin implementar Spring Security pesado en cada microservicio o un API Gateway.

### Decisi�n
Implementar un OncePerRequestFilter manual (JwtAuthenticationFilter) que extraiga el token de la cabecera HTTP y valide su autenticidad llamando directamente al endpoint /api/auth/validate del Auth Service v�a RestTemplate.

### Consecuencias
? Protecci�n efectiva tipo Zero-Trust en cada microservicio.
? No se requiere acoplar la librer�a JWT ni compartir claves secretas entre servicios.
?? A�ade latencia de red (una llamada HTTP extra) a cada petici�n entrante.
