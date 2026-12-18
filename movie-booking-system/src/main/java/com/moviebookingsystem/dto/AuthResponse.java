package com.moviebookingsystem.dto;

import com.moviebookingsystem.common.enums.UserRole;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Authentication response containing signed JWT access token and user details")
public record AuthResponse(
        @Schema(
                description = "Signed HS256 JWT access token for authenticated requests",
                example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJtb3ZpZS1ib29raW5nLXN5c3RlbSIsInN1YiI6IjEiLCJlbWFpbCI6ImRlbW9AbW92aWVib29raW5nc3lzdGVtLmxvY2FsIiwicm9sZSI6IkNVU1RPTUVSIn0.signature"
        )
        String token,

        @Schema(description = "Token type", example = "Bearer")
        String tokenType,

        @Schema(description = "Token time-to-live in seconds", example = "3600")
        long expiresInSeconds,

        @Schema(description = "Authenticated user ID", example = "1")
        Long userId,

        @Schema(description = "User email", example = "demo@moviebookingsystem.local")
        String email,

        @Schema(description = "User full name", example = "Demo Customer")
        String fullName,

        @Schema(description = "User role", example = "CUSTOMER")
        UserRole role,

        @Schema(description = "Timestamp when the token was issued", example = "2026-12-18T06:10:00")
        LocalDateTime issuedAt
) {
}
