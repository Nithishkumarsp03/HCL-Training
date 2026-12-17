
package com.get.student.dto;

public record StudentResponse(
        Long id,
        String name,
        String email,
        String department,
        Integer semester,
        Double marks
) {
}
