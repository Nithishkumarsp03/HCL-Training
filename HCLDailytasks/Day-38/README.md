# Day 38 — JWT Authentication

## Objective

Implement JWT-based stateless authentication with access tokens, refresh tokens, token validation and logout revocation.

## Technologies

- Java 17
- Spring Boot 3.5.16
- Spring Security
- JJWT 0.12.6
- MySQL

## JWT Structure

A JWT consists of three parts:

1. Header — Token type and signing algorithm.
2. Payload — Claims such as username, expiration and token ID.
3. Signature — Verifies token integrity and authenticity.

## Authentication Flow

1. User submits username and password.
2. Server authenticates credentials.
3. Server generates access and refresh tokens.
4. Client sends access token in the Authorization header.
5. JWT filter validates signature, expiry and revocation.
6. Refresh endpoint issues a new access token and rotates the refresh token.
7. Logout revokes the tokens.

## Token Expiration

| Token | Expiration |
|---|---|
| Access Token | 5 minutes |
| Refresh Token | 7 days |

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/login` | Authenticate and issue tokens |
| POST | `/api/auth/refresh` | Refresh and rotate tokens |
| POST | `/api/auth/logout` | Revoke tokens |
| GET | `/api/books` | Access protected resource |

## Testing

1. Login and obtain both tokens.
2. Access `/api/books` using the access token.
3. Wait for access token expiry or test with a short-lived token.
4. Use the refresh token to obtain new tokens.
5. Access the protected endpoint using the new access token.
6. Modify the access token and verify rejection.
7. Logout and verify that the revoked access token is rejected.
8. Attempt to reuse the old refresh token and verify rejection.

## Important Concepts

- JWT signature prevents undetected token modification.
- Access tokens should have short lifetimes.
- Refresh tokens should be rotated after use.
- Stateless authentication avoids server-side HTTP sessions.
- Revocation lists allow logout before token expiration.

## Production Considerations

The assignment uses in-memory token storage for simplicity. It loses revocation data when the application restarts and is unsuitable for multiple server instances.

For production:
- Store refresh-token records in a database or Redis.
- Persist access-token revocation records until their expiry.
- Use HTTPS.
- Keep signing keys outside source control.
- Implement refresh-token reuse detection.
- Use secure token storage on clients.

## Submission Checklist

- [ ] Login endpoint
- [ ] Refresh endpoint
- [ ] Logout endpoint
- [ ] JWT service
- [ ] OncePerRequestFilter
- [ ] Five-minute access-token expiry
- [ ] Refresh-token rotation
- [ ] Token tampering test
- [ ] Logout/revocation test
- [ ] README documentation

