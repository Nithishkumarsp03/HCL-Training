package com.get.books.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Book details response")
public record BookResponse(

        @Schema(example = "1")
        Long id,

        @Schema(example = "Clean Code")
        String title,

        @Schema(example = "author@example.com")
        String authorEmail,

        @Schema(example = "9780132350884")
        String isbn,

        @Schema(example = "500.0")
        Double price
) {}