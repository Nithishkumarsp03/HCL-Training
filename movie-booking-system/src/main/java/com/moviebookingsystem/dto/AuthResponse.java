package com.moviebookingsystem.dto;

import com.moviebookingsystem.common.enums.UserRole;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Authentication response containing access token and user details")
public record AuthResponse(
        @Schema(description = "Bearer access token for authenticated requests", example = "mbs_a1b2c3d4e5f67890")
        String token,

        @Schema(description = "Token type", example = "Bearer")
        String tokenType,

        @Schema(description = "Authenticated user ID", example = "1")
        Long userId,

        @Schema(description = "User email", example = "demo@moviebookingsystem.local")
        String email,

        @Schema(description = "User full name", example = "Demo Customer")
        String fullName,

        @Schema(description = "User role", example = "CUSTOMER")
        UserRole role,

        @Schema(description = "Timestamp when the token was issued", example = "2026-12-17T10:35:00")
        LocalDateTime issuedAt
) {
}
