package com.get.books.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IsbnValidator
        implements ConstraintValidator<ValidIsbn, String> {

    @Override
    public boolean isValid(
            String isbn,
            ConstraintValidatorContext context
    ) {
        if (isbn == null || isbn.isBlank()) {
            return true; // @NotBlank handles empty values
        }

        String value = isbn.replaceAll("[- ]", "");

        return value.matches("\\d{13}");
    }
}