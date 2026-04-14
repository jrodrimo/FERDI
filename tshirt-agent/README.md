# T-Shirt Agent Starter

Java/Spring Boot starter backend for an AI-assisted T-shirt customization platform.

## Included

- Clean package structure
- Manufacturer catalog model
- Design configuration flow
- Validation service
- Fit recommendation service
- Agent orchestration stub
- JSON production spec endpoint
- PDF export endpoint
- H2 local database for quick start
- PostgreSQL-ready configuration profile

## Tech stack

- Java 21
- Spring Boot 3.5.13
- Spring Web
- Spring Data JPA
- H2 for local dev
- PostgreSQL runtime dependency
- Apache PDFBox

## Run locally

```bash
mvn spring-boot:run
```

The app starts on:

```text
http://localhost:8080
```

H2 console:

```text
http://localhost:8080/h2-console
```

## Example API flow

### 1. Create configuration

```bash
curl -X POST http://localhost:8080/api/configurations
```

### 2. Set basic options

```bash
curl -X POST http://localhost:8080/api/configurations/{id}/basic-options   -H "Content-Type: application/json"   -d '{
    "fabricCode": "COTTON240",
    "cutCode": "OVERSIZED",
    "bodyColorCode": "BLACK",
    "printMethodCode": "SCREEN_PRINT"
  }'
```

### 3. Set measurements

```bash
curl -X POST http://localhost:8080/api/configurations/{id}/measurements   -H "Content-Type: application/json"   -d '{
    "chest": 102,
    "shoulder": 46,
    "bodyLength": 72,
    "sleeveLength": 22
  }'
```

### 4. Set print colours

```bash
curl -X POST http://localhost:8080/api/configurations/{id}/print-colors   -H "Content-Type: application/json"   -d '{"printColorCodes": ["WHITE", "CREAM"]}'
```

### 5. Add placement

```bash
curl -X POST http://localhost:8080/api/configurations/{id}/placements   -H "Content-Type: application/json"   -d '{
    "placements": [
      {
        "zoneCode": "BACK_CENTER",
        "widthCm": 28,
        "heightCm": 35,
        "offsetX": 0,
        "offsetY": 0,
        "artworkAssetId": "demo-artwork-1"
      }
    ]
  }'
```

### 6. Validate

```bash
curl -X POST http://localhost:8080/api/configurations/{id}/validate
```

### 7. Get production spec

```bash
curl http://localhost:8080/api/configurations/{id}/production-spec
```

### 8. Export PDF

```bash
curl -OJ http://localhost:8080/api/configurations/{id}/production-spec.pdf
```

## Notes

- Catalog data is seeded at startup.
- Validation is rule-based and easy to extend.
- The AI agent layer is intentionally simple and safe: it does not bypass validation.
- Rendering and image generation are left as future external integrations.

## Suggested next steps

- Add authentication
- Add artwork upload/storage
- Add manufacturer-specific rules tables
- Add frontend configurator
- Add LLM integration for guided conversations
- Add PostgreSQL docker-compose profile
