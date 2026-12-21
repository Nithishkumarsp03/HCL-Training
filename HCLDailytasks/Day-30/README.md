# Day 30 – Bean Validation & Global Exception Handling

## Objective

Implement DTO validation, custom ISBN validation, and centralized error handling using Spring Boot.

## Features

- `@Valid` for request validation.
- `@NotBlank`, `@Email`, `@Size`, and `@Positive`.
- Custom `@ValidIsbn` annotation.
- `@RestControllerAdvice` for global exception handling.
- `ProblemDetail` responses following RFC 7807.
- Field-level validation error details.
- HTTP status mapping for validation and missing resources.

## Run

```bash
mvn spring-boot:run
```

Base URL: `http://localhost:8080`

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/books` | Create a book |
| GET | `/api/v1/books` | Get all books |
| GET | `/api/v1/books/1` | Get book by ID |

## Valid request

```json
{
  "title": "Clean Code",
  "authorEmail": "author@example.com",
  "isbn": "9780132350884",
  "price": 500
}
```

## Invalid request

```json
{
  "title": "A",
  "authorEmail": "invalid-email",
  "isbn": "12345",
  "price": -10
}
```

Expected response: HTTP 400 Bad Request.

Example:

```json
{
  "type": "https://example.com/problems/validation",
  "title": "Validation Failed",
  "status": 400,
  "detail": "One or more fields contain invalid values",
  "fieldErrors": [
    {
      "field": "title",
      "message": "Title must contain 2-100 characters"
    },
    {
      "field": "authorEmail",
      "message": "Enter a valid author email"
    },
    {
      "field": "isbn",
      "message": "Invalid ISBN format"
    },
    {
      "field": "price",
      "message": "Price must be greater than zero"
    }
  ]
}
```

## Test cases

1. Submit a valid book – expect 201.
2. Submit a blank title – expect 400.
3. Submit an invalid email – expect 400.
4. Submit an invalid ISBN – expect 400.
5. Submit a negative price – expect 400.
6. Request a nonexistent book – expect 404.

## Learning outcomes

- Validate incoming REST API requests.
- Create custom Bean Validation annotations.
- Handle exceptions centrally.
- Return structured API errors using ProblemDetail.
- Map application exceptions to HTTP status codes.

**Note:** This project uses in-memory storage. Data resets when the application restarts.