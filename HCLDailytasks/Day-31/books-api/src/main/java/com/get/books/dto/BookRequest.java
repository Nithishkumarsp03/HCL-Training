package com.get.books.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Book creation request")
public record BookRequest(

        @NotBlank
        @Size(min = 2, max = 100)
        @Schema(example = "Clean Code")
        String title,

        @NotBlank
        @Email
        @Schema(example = "author@example.com")
        String authorEmail,

        @NotBlank
        @Schema(example = "9780132350884")
        String isbn,

        @NotNull
        @Positive
        @Schema(example = "500.0")
        Double price
) {}