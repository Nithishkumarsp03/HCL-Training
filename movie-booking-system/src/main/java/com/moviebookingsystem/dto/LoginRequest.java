package com.moviebookingsystem.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request payload for user login")
public record LoginRequest(
        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Schema(description = "Registered email address", example = "demo@moviebookingsystem.local")
        String email,

        @NotBlank(message = "Password is required")
        @Schema(description = "Account password", example = "demo123")
        String password
) {
}
