# Day 28 – Spring Boot Books REST API

## Objective
Build a RESTful Books API using Spring Boot with in-memory storage.

## Concepts Covered
- @RestController and @RequestMapping
- @GetMapping, @PostMapping, @PutMapping, @DeleteMapping
- @PathVariable and @RequestParam
- @RequestBody and ResponseEntity
- Request and Response DTOs using Java records
- DTO-to-Entity mapping layer
- HTTP status codes and Location header
- Request validation

## API Endpoints

| Method | Endpoint | Description | Response |
|---|---|---|---|
| GET | `/api/v1/books` | Get all books | 200 |
| GET | `/api/v1/books/{id}` | Get book by ID | 200 / 404 |
| GET | `/api/v1/books?title=Java` | Search by title | 200 |
| GET | `/api/v1/books?author=Martin` | Search by author | 200 |
| POST | `/api/v1/books` | Create book | 201 |
| PUT | `/api/v1/books/{id}` | Update book | 200 / 404 |
| DELETE | `/api/v1/books/{id}` | Delete book | 204 / 404 |

## Sample POST Request

```json
{
  "title": "Spring in Action",
  "author": "Craig Walls",
  "isbn": "9781617297571",
  "price": 599.00
}
```

## Run Application

```bash
mvn spring-boot:run
```

Base URL: `http://localhost:8080/api/v1/books`

## Implementation Details

- Used ConcurrentHashMap for in-memory book storage.
- Used AtomicLong for generating book IDs.
- Used Java records for request and response DTOs.
- Implemented a separate mapper for converting DTOs and model objects.
- Used constructor injection.
- Used query parameters for searching books.
- Returned HTTP 201 with a Location header when creating a book.
- Returned HTTP 204 after successful deletion.
- Added request validation using Jakarta Validation.

## Testing

Test all CRUD and search endpoints using Postman.

**Note:** Data is stored in memory and resets when the application restarts.