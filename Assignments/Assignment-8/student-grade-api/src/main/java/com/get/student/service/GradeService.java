package com.get.student.service;

import com.get.student.dto.GradeResponse;
import com.get.student.entity.Student;
import com.get.student.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class GradeService {

    private final StudentRepository repository;
    private final GradeCalculator calculator;

    public GradeService(StudentRepository repository,
                        GradeCalculator calculator) {
        this.repository = repository;
        this.calculator = calculator;
    }

    public GradeResponse getGrade(Long studentId) {
        Student student = repository.findById(studentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found"));

        return new GradeResponse(
                student.getId(),
                student.getName(),
                student.getMarks(),
                calculator.calculate(student.getMarks())
        );
    }
}