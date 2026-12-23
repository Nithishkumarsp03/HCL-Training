# Day 31 – OpenAPI 3.0 & Swagger

## Objective

Document and validate the Books REST API using OpenAPI 3.0 and Swagger UI.

## Features

- Swagger UI integration using springdoc-openapi.
- API descriptions using `@Operation`.
- HTTP responses using `@ApiResponse`.
- DTO documentation using `@Schema`.
- Request examples using `@ExampleObject`.
- Global error response documentation.
- OpenAPI JSON specification export.

## Run the application

```bash
mvn spring-boot:run
```

## Swagger UI

Open:

```text
http://localhost:8080/swagger-ui/index.html
```

## OpenAPI JSON

Open:

```text
http://localhost:8080/v3/api-docs
```

Save the response as:

```text
openapi.json
```

## Validate the specification

### Option 1 – Online

1. Open https://editor.swagger.io/
2. Paste the contents of `openapi.json`.
3. Check for validation errors.

### Option 2 – CLI

Install the Swagger CLI:

```bash
npm install -g @apidevtools/swagger-cli
```

Validate:

```bash
swagger-cli validate openapi.json
```

## Contract-first vs Code-first

| Approach | Description |
|---|---|
| Code-first | Generate API specification from controller annotations and code. |
| Contract-first | Design the OpenAPI specification first, then implement the API based on it. |

This project uses **Code-first**.

## Test endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/books` | Create book |
| GET | `/api/v1/books` | Get all books |
| GET | `/api/v1/books/{id}` | Get book by ID |

### Sample POST request

```json
{
  "title": "Clean Code",
  "authorEmail": "author@example.com",
  "isbn": "9780132350884",
  "price": 500
}
```

## Expected validation evidence

- Swagger UI displays all three endpoints.
- Request DTO fields show their examples.
- POST endpoint documents 201 and 400 responses.
- GET by ID documents 200 and 404 responses.
- Exported `openapi.json` passes validation.

**Note:** This is an in-memory project. Data resets when the application restarts.