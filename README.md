# Prices API

Servicio REST que devuelve el precio aplicable a un producto de una cadena en una fecha dada, resolviendo solapamientos de tarifas por prioridad.

## Stack

- Java 21
- Spring Boot 4.1
- H2 en memoria
- Maven (wrapper incluido)

## Ejecución

Con Maven:

```bash
./mvnw spring-boot:run
```

Con Docker:

```bash
docker build -t prices-api .
docker run --rm -p 8080:8080 prices-api
```

La aplicación arranca en `http://localhost:8080` e inicializa la base de datos con los datos de ejemplo

## Documentación de la API

Con la aplicación levantada, SwaggerUI está disponible en `http://localhost:8080/swagger-ui/index.html`, servido directamente desde el contrato OpenAPI del proyecto.

## Uso

Endpoint de consulta:

GET /api/v1/prices?applicationDate={ISO-8601}&productId={id}&brandId={id}


Ejemplo:

```bash
curl "http://localhost:8080/api/v1/prices?applicationDate=2020-06-14T16:00:00&productId=35455&brandId=1"
```

Respuesta:

```json
{"productId":35455,"brandId":1,"priceList":2,"startDate":"2020-06-14T15:00:00","endDate":"2020-06-14T18:30:00","price":25.45,"currency":"EUR"}
```

Errores gestionados: `404` si no existe precio aplicable, `400` si faltan parámetros o son inválidos.

## Casos de validación

Los cinco casos del enunciado, con el precio esperado:

```bash
curl "http://localhost:8080/api/v1/prices?applicationDate=2020-06-14T10:00:00&productId=35455&brandId=1"   # 35.50 (tarifa 1)
curl "http://localhost:8080/api/v1/prices?applicationDate=2020-06-14T16:00:00&productId=35455&brandId=1"   # 25.45 (tarifa 2)
curl "http://localhost:8080/api/v1/prices?applicationDate=2020-06-14T21:00:00&productId=35455&brandId=1"   # 35.50 (tarifa 1)
curl "http://localhost:8080/api/v1/prices?applicationDate=2020-06-15T10:00:00&productId=35455&brandId=1"   # 30.50 (tarifa 3)
curl "http://localhost:8080/api/v1/prices?applicationDate=2020-06-16T21:00:00&productId=35455&brandId=1"   # 38.95 (tarifa 4)
```

## Tests

```bash
./mvnw clean verify
```

Ejecuta los tests unitarios (regla de resolución por prioridad) y la suite e2e de Karate, que levanta la aplicación en un puerto aleatorio y valida por HTTP los cinco casos del enunciado más los errores 404 y 400.

Informes generados:

- Karate: `target/karate-reports/karate-summary.html`
- Cobertura (JaCoCo): `target/site/jacoco/index.html`  (excluye las clases generadas desde el contrato OpenAPI y la clase main)

## Diseño

Arquitectura hexagonal:

- `domain`: modelo, puertos y excepciones de negocio. Sin dependencias de framework.
- `application`: casos de uso. Implementa los puertos de entrada; la regla de resolución por prioridad vive aquí.
- `infrastructure`: adaptadores. REST (controller generado desde contrato OpenAPI), persistencia (JPA/H2) y configuración de beans.

API-first: el contrato (`src/main/resources/openapi/prices-api.yaml`) es la fuente de verdad; las interfaces y DTOs del adaptador REST se generan en tiempo de build.

El esquema de base de datos se define en `schema.sql` (no se delega en el ORM) y los datos de ejemplo se cargan desde `data.sql`.

## Git workflow

Git Flow: `main` contiene solo releases etiquetadas; `develop` integra las features, cada una desarrollada en su rama `feature/*` y mergeada mediante pull request. Las versiones se estabilizan en ramas `release/*` antes de llegar a `main`.