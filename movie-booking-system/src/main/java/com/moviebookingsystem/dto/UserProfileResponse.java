package com.moviebookingsystem.dto;

import com.moviebookingsystem.common.enums.UserRole;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Authenticated user profile response")
public record UserProfileResponse(
        @Schema(description = "Unique user ID", example = "1")
        Long id,

        @Schema(description = "User email address", example = "demo@moviebookingsystem.local")
        String email,

        @Schema(description = "User full name", example = "Demo Customer")
        String fullName,

        @Schema(description = "User role", example = "CUSTOMER")
        UserRole role,

        @Schema(description = "Account creation timestamp", example = "2026-12-17T09:50:00")
        LocalDateTime createdAt
) {
}
