# Day 26 – REST API Design: School Library

## Objective
Understand REST principles, HTTP methods, status codes, resource naming, idempotency, and statelessness.

## Concepts Covered
- GET, POST, PUT, PATCH, DELETE
- Resource-based URL design
- HTTP status codes
- Safe and idempotent methods
- Stateless REST architecture
- API versioning
- Resource nesting
- HATEOAS awareness

## Practical Implementation

Created a School Library REST API using Spring Boot.

### API Endpoints

| Method | Endpoint | Description | Status |
|---|---|---|---|
| GET | `/api/v1/books` | Get all books | 200 |
| GET | `/api/v1/books/{id}` | Get book by ID | 200 / 404 |
| POST | `/api/v1/books` | Create a book | 201 |
| PUT | `/api/v1/books/{id}` | Replace a book | 200 / 404 |
| PATCH | `/api/v1/books/{id}` | Partially update a book | 200 / 400 / 404 |
| DELETE | `/api/v1/books/{id}` | Delete a book | 204 / 404 |

### Additional School Library Resources

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/members` | Get library members |
| GET | `/api/v1/loans` | Get book loans |
| POST | `/api/v1/books/{id}/loans` | Create a loan for a book |
| GET | `/api/v1/members/{id}/loans` | Get loans for a member |

## HTTP Status Codes

| Code | Meaning |
|---|---|
| 200 | OK |
| 201 | Created |
| 204 | No Content |
| 400 | Bad Request |
| 401 | Unauthorized |
| 403 | Forbidden |
| 404 | Not Found |
| 409 | Conflict |
| 422 | Unprocessable Content |
| 500 | Internal Server Error |

## Bad Endpoint Design – Corrections

| Poor Design | Improved Design |
|---|---|
| GET `/deleteBook?id=5` | DELETE `/api/v1/books/5` |
| GET `/getAllBooks` | GET `/api/v1/books` |
| POST `/createBook` | POST `/api/v1/books` |
| GET `/getBook?id=5` | GET `/api/v1/books/5` |
| POST `/updateBook?id=5` | PUT `/api/v1/books/5` |
| POST `/removeStudent?id=2` | DELETE `/api/v1/students/2` |
| GET `/searchBooksByAuthor` | GET `/api/v1/books?author=Martin` |
| GET `/borrowBook?id=5` | POST `/api/v1/books/5/loans` |
| GET `/returnBook?id=5` | POST `/api/v1/loans/5/return` |
| GET `/updateBookStatus?id=5` | PATCH `/api/v1/books/5` |

## Idempotency and Statelessness

- GET: Safe and idempotent.
- PUT: Idempotent.
- DELETE: Idempotent in its intended effect.
- POST: Generally not idempotent.
- PATCH: Depends on the operation.
- Statelessness: Each request contains the information required to process it; the server does not rely on client session state.

## Execution

```bash
mvn spring-boot:run
```

Test using Postman or curl:

```bash
curl http://localhost:8080/api/v1/books
```

## Outcome

Designed and implemented RESTful endpoints using appropriate HTTP methods, resource-based URLs, status codes, and API versioning.