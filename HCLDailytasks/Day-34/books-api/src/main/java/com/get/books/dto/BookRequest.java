package com.get.books.dto;

import jakarta.validation.constraints.*;

public record BookRequest(
        @NotBlank @Size(min = 2, max = 100)
        String title,

        @NotBlank
        String author,

        @NotNull @Positive
        Double price
) {}