package com.get.books.dto;

import com.get.books.validation.ValidIsbn;
import jakarta.validation.constraints.*;

public record BookRequest(

        @NotBlank(message = "Title is required")
        @Size(min = 2, max = 100, message = "Title must contain 2-100 characters")
        String title,

        @NotBlank(message = "Author email is required")
        @Email(message = "Enter a valid author email")
        String authorEmail,

        @NotBlank(message = "ISBN is required")
        @ValidIsbn
        String isbn,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than zero")
        Double price
) {}