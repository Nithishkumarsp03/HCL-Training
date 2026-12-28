# Day 34 – AI-Assisted CRUD Development & Code Review

## Objective

Generate a complete CRUD module using GitHub Copilot, review the generated code, identify REST API violations, and correct them.

## Copilot prompt

Use this prompt in GitHub Copilot Chat:

```text
Generate a complete Spring Boot CRUD REST API for a Book entity.

Requirements:
1. Use Controller, Service, Repository and Entity layers.
2. Use DTOs instead of exposing entities.
3. Use constructor injection.
4. Implement GET, POST, PUT and DELETE.
5. Use correct HTTP status codes.
6. Add Bean Validation with @Valid.
7. Add pagination and sorting.
8. Use @Transactional where required.
9. Handle missing resources properly.
10. Follow REST API naming conventions.
```

## Code review checklist

| Potential issue | Correction |
|---|---|
| Entity exposed directly | Use DTOs |
| Wrong HTTP status | Use 201, 204, 400, 404 appropriately |
| Verbs in URLs | Use resource-based URLs |
| Missing validation | Add `@Valid` and constraints |
| Field injection | Use constructor injection |
| No pagination | Use `Pageable` |
| Missing transactions | Use `@Transactional` |
| No exception handling | Add `@RestControllerAdvice` |

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/v1/books` | Get all books |
| GET | `/api/v1/books/{id}` | Get book |
| POST | `/api/v1/books` | Create book |
| PUT | `/api/v1/books/{id}` | Update book |
| DELETE | `/api/v1/books/{id}` | Delete book |

## Submission checklist

- Generate CRUD code using Copilot.
- Review the AI-generated output.
- Identify at least five issues.
- Correct the identified issues.
- Test all CRUD endpoints using Postman.

**Expected outcome:** A validated, maintainable CRUD API following REST conventions and Spring Boot best practices.