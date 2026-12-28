package com.get.student.service;

import org.springframework.stereotype.Component;

@Component
public class GradeCalculator {

    public String calculate(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }

        if (marks >= 75) return "DISTINCTION";
        if (marks >= 50) return "PASS";
        return "FAIL";
    }
}