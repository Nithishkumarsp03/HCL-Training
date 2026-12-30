
# Day 37 — Spring Security: Secure Books API

## Objective

Secure a Spring Boot Books API using Spring Security, database-backed authentication, BCrypt password hashing and role-based authorization.

## Technologies

- Java 17
- Spring Boot 3.5.16
- Spring Security
- Spring Data JPA
- MySQL
- BCrypt
- HTTP Basic Authentication

## Security Features

1. Database-backed user registration.
2. BCrypt password encryption.
3. USER and ADMIN roles.
4. Custom UserDetailsService.
5. DaoAuthenticationProvider.
6. URL-based authorization.
7. Method-level authorization using `@PreAuthorize`.
8. Custom JSON responses for 401 and 403.
9. CORS configuration.

## Authentication vs Authorization

| Authentication | Authorization |
|---|---|
| Verifies user identity | Checks user permissions |
| Username and password | Roles and authorities |
| Who are you? | What can you access? |

## Role vs Authority

- Role: A high-level user category, such as ADMIN or USER.
- Authority: A specific permission granted to a user.
- Spring Security commonly represents roles using the `ROLE_` prefix.

## API Endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/books` | USER, ADMIN |
| POST | `/api/books` | ADMIN |
| DELETE | `/api/books/{id}` | ADMIN |

## Run Instructions

1. Create a MySQL database:

```sql
CREATE DATABASE secure_books_db;
```

2. Configure database credentials using environment variables:

```text
DB_USERNAME=root
DB_PASSWORD=your_password
```

3. Start the application:

```bash
mvn clean install
mvn spring-boot:run
```

4. Register a user using `/api/auth/register`.

5. Promote an account to ADMIN using the SQL statement provided in the assignment.

6. Test the endpoints using Postman.

## Important Concepts

### BCrypt

Passwords are stored as BCrypt hashes instead of plain text.

### SecurityFilterChain

Defines which requests are public and which require authentication or specific roles.

### UserDetailsService

Loads user details and authorities from the database.

### PasswordEncoder

Verifies passwords using BCrypt.

### @PreAuthorize

Enforces authorization at the service method level.

### CSRF

CSRF protects browser-based applications from forged requests. It is disabled in this stateless HTTP Basic API exercise. Do not copy this configuration blindly into cookie/session-based applications.

### CORS

Controls which browser origins can access the API. This project permits `http://localhost:5173` as an example frontend origin.

## Important Authentication Note

This project uses HTTP Basic authentication, not JWT.

The login endpoint verifies credentials and returns a response. Clients must still send the Basic Authorization header with each protected request. The response does not contain an access token.

## Submission Checklist

- [ ] Spring Security configuration
- [ ] Database-backed users
- [ ] BCrypt password hashing
- [ ] USER and ADMIN roles
- [ ] URL-based authorization
- [ ] @PreAuthorize implementation
- [ ] Custom 401 JSON response
- [ ] Custom 403 JSON response
- [ ] Postman testing screenshots
- [ ] README documentation

## Expected Outcome

Understand Spring Security's filter chain, authentication, authorization, password encoding, roles, authorities, method security, CSRF and CORS.
