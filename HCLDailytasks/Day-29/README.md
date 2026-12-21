# Day 29 – Content Negotiation & Advanced Request Mapping

## Objective

Extend the Books REST API with JSON/XML content negotiation, partial updates, and nested author-book resources.

## Features

1. **Content negotiation:** Supports JSON and XML responses using the `Accept` header.
2. **Request mapping:** Uses `produces` and `consumes` to define supported media types.
3. **PATCH:** Updates only the supplied book fields.
4. **Nested resources:** Retrieves books belonging to a specific author.
5. **API versioning:** Uses `/api/v1` in endpoint URLs.

## Run

```bash
mvn spring-boot:run
```

Base URL: `http://localhost:8080`

## API testing

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/v1/books` | Get all books |
| GET | `/api/v1/books/1` | Get book by ID |
| POST | `/api/v1/books` | Create book |
| PATCH | `/api/v1/books/1` | Partially update book |
| GET | `/api/v1/authors/1/books` | Get author's books |

### Test JSON response

Header:

```http
Accept: application/json
```

### Test XML response

Header:

```http
Accept: application/xml
```

### Test PATCH

```json
{
  "title": "Clean Code - Updated"
}
```

Only the title changes; other fields remain unchanged.

### Test nested resource

```http
GET /api/v1/authors/1/books
```

## Expected learning

- Understand `Accept` and `Content-Type`.
- Configure JSON/XML response formats.
- Use `produces` and `consumes`.
- Implement partial updates with PATCH.
- Design nested REST resources.
- Understand URI-based API versioning.

**Note:** This is an in-memory learning project. Data resets when the application restarts.