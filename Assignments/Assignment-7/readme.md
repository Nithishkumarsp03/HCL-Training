# Assignment 7 – Spring Security and JWT

## Objective

Implement JWT-based authentication and role-based authorization using Spring Security.

## Concepts Covered

- Spring Security configuration
- Authentication and authorization
- JWT generation and validation
- BCrypt password hashing
- SecurityFilterChain
- OncePerRequestFilter
- Stateless authentication
- Role-based authorization
- Token expiry and signature validation

## Test Credentials

| Role | Username | Password |
|---|---|---|
| ADMIN | admin | Admin@123 |
| STUDENT | student | Student@123 |

**These credentials are for local testing only.**

## API Endpoints

| Method | Endpoint | Access | Expected Status |
|---|---|---|---|
| POST | `/api/v1/auth/login` | Public | 200 |
| GET | `/api/v1/student/profile` | STUDENT | 200 / 401 / 403 |
| GET | `/api/v1/admin/dashboard` | ADMIN | 200 / 401 / 403 |

## Run Application

```bash
mvn spring-boot:run
```

## Postman Testing

### 1. Login

POST `http://localhost:8080/api/v1/auth/login`

```json
{
  "username": "student",
  "password": "Student@123"
}
```

Copy the returned access token.

### 2. Student Profile

GET `http://localhost:8080/api/v1/student/profile`

Header:

```text
Authorization: Bearer YOUR_ACCESS_TOKEN
```

Expected: 200 OK.

### 3. Admin Dashboard

GET `http://localhost:8080/api/v1/admin/dashboard`

Use the student token.

Expected: 403 Forbidden.

Login using the admin credentials and retry.

Expected: 200 OK.

### 4. Test Unauthorized Access

Call either protected endpoint without a token.

Expected: 401 Unauthorized.

### 5. Test Invalid Credentials

Attempt login with an incorrect password.

Expected: 401 Unauthorized.

## Token Security

- Access token expires after 15 minutes.
- JWT signature is verified using the configured signing key.
- Expired tokens are rejected.
- User roles are loaded from the authenticated user details.
- Refresh tokens are not implemented in this lab.

### Refresh Token Risks

- Theft can allow attackers to obtain new access tokens.
- Long-lived refresh tokens increase the impact of compromise.
- Reuse of revoked tokens can enable account takeover.
- Refresh token rotation and reuse detection should be implemented.

## Security Review Checklist

| No. | Potential weakness | Recommended improvement |
|---|---|---|
| 1 | Hardcoded demo credentials | Use database-backed user accounts |
| 2 | Secret configured with a demo fallback | Store production secrets in a secret manager |
| 3 | No refresh-token mechanism | Implement secure rotation and revocation |
| 4 | No login rate limiting | Add throttling and brute-force protection |
| 5 | No account lockout policy | Implement temporary lockout after repeated failures |
| 6 | No audit logging | Log authentication and authorization events |
| 7 | No HTTPS enforcement in this local lab | Require HTTPS in production |
| 8 | No token revocation mechanism | Implement token denylisting or short-lived tokens with revocation strategy |
| 9 | No persistent user management | Use a database-backed UserDetailsService |
| 10 | CSRF disabled | Keep disabled only for stateless bearer-header authentication; reassess if cookies are used |
