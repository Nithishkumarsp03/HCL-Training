# Day 36 — Sprint Review

## 1. Project Details

**Project:** Movie Ticket Booking System  
**Framework:** Spring Boot  
**API Documentation:** Swagger / OpenAPI

## 2. Sprint Demo

**Demo Duration:** 5 Minutes

| Time | Demonstration |
|---|---|
| 1 min | Project architecture and API overview |
| 1 min | Create and retrieve movie details |
| 1 min | Movie show and seat availability APIs |
| 1 min | Ticket booking and booking retrieval |
| 1 min | Validation, error handling and Swagger documentation |

## 3. Features Demonstrated

- REST API development using Spring Boot.
- Controller, Service and Repository separation.
- DTO-based request and response handling.
- Database integration using Spring Data JPA.
- Request validation and exception handling.
- API documentation using Swagger.

## 4. Questions and Answers

**Q1. Why do we use DTOs instead of returning entities directly?**

Answer: DTOs separate internal database models from API responses. They improve security, prevent unnecessary data exposure and provide control over response structure.

**Q2. Why is `@Transactional` used in the service layer?**

Answer: It ensures database operations execute within a transaction. If an operation fails, changes can be rolled back to maintain data consistency.

## 5. Demo Checklist

- [ ] Application starts successfully.
- [ ] Swagger UI opens.
- [ ] GET API works.
- [ ] POST API works.
- [ ] Validation errors are demonstrated.
- [ ] Correct HTTP status codes are returned.
- [ ] Two questions answered.