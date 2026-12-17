package com.moviebookingsystem.dto;

import com.moviebookingsystem.common.enums.UserRole;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request payload for registering a new user account")
public record RegisterRequest(
        @NotBlank(message = "Full name is required")
        @Schema(description = "User full name", example = "Alice Johnson")
        String fullName,

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Schema(description = "Unique email address", example = "alice@example.com")
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        @Schema(description = "Account password (minimum 6 characters)", example = "secret123")
        String password,

        @Schema(description = "Optional user role (defaults to CUSTOMER)", example = "CUSTOMER")
        UserRole role
) {
}
