package com.get.student.dto;

public record GradeResponse(
        Long studentId,
        String studentName,
        int marks,
        String grade
) {}