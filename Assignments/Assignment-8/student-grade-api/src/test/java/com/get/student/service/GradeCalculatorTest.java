package com.get.student.service;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    @ParameterizedTest
    @CsvSource({
            "0, FAIL",
            "49, FAIL",
            "50, PASS",
            "74, PASS",
            "75, DISTINCTION",
            "100, DISTINCTION"
    })
    void shouldCalculateGrade(int marks, String expected) {
        assertEquals(expected, calculator.calculate(marks));
    }
}