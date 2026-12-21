
# JWT Authentication Flow

```mermaid
flowchart TD
    A[Client sends username and password] --> B[POST /api/v1/auth/login]
    B --> C[AuthenticationManager]
    C --> D[UserDetailsService]
    D --> E[BCrypt password verification]
    E -->|Invalid credentials| F[401 Unauthorized]
    E -->|Valid credentials| G[JwtService generates signed JWT]
    G --> H[Client receives access token]
    H --> I[Client sends protected request]
    I --> J[Authorization Bearer token]
    J --> K[JwtAuthenticationFilter]
    K --> L[Verify signature and expiry]
    L -->|Invalid or expired| M[401 Unauthorized]
    L -->|Valid| N[Load user authorities]
    N --> O[Spring Security authorization]
    O -->|Insufficient role| P[403 Forbidden]
    O -->|Authorized| Q[Controller returns response]
```

## Flow Explanation

1. Client submits login credentials.
2. AuthenticationManager authenticates the user.
3. BCryptPasswordEncoder verifies the password.
4. JwtService creates a signed access token.
5. Client stores the token and sends it in the Authorization header.
6. JwtAuthenticationFilter validates the token.
7. Spring Security checks the user's role.
8. Authorized requests reach the controller.

## Token Validation

- Signature validation ensures the token was signed using the expected secret.
- Expiration validation rejects tokens after their expiry time.
- Username is extracted from the validated token.
- User authorities are loaded before endpoint authorization.
