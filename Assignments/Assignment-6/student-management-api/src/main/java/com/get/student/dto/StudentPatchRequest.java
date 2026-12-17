
package com.get.student.dto;

import jakarta.validation.constraints.*;

public record StudentPatchRequest(

        @Size(min = 2, max = 100,
                message = "Name must contain 2 to 100 characters")
        String name,

        @Email(message = "Enter a valid email address")
        String email,

        @Size(max = 50,
                message = "Department cannot exceed 50 characters")
        String department,

        @Min(value = 1, message = "Semester must be at least 1")
        @Max(value = 8, message = "Semester cannot exceed 8")
        Integer semester,

        @DecimalMin(value = "0.0",
                message = "Marks cannot be negative")
        @DecimalMax(value = "100.0",
                message = "Marks cannot exceed 100")
        Double marks

) {
}
