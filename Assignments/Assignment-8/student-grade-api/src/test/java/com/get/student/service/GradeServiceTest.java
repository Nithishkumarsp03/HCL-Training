package com.get.student.service;

import com.get.student.dto.GradeResponse;
import com.get.student.entity.Student;
import com.get.student.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GradeServiceTest {

    @Mock
    private StudentRepository repository;

    @Mock
    private GradeCalculator calculator;

    @InjectMocks
    private GradeService gradeService;

    @Test
    void shouldReturnStudentGrade() {
        Student student = new Student("Arun", 85);

        when(repository.findById(1L)).thenReturn(Optional.of(student));
        when(calculator.calculate(85)).thenReturn("DISTINCTION");

        GradeResponse response = gradeService.getGrade(1L);

        assertEquals("Arun", response.studentName());
        assertEquals(85, response.marks());
        assertEquals("DISTINCTION", response.grade());

        verify(repository).findById(1L);
        verify(calculator).calculate(85);
    }

    @Test
    void shouldThrowExceptionWhenStudentDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> gradeService.getGrade(99L));

        verify(repository).findById(99L);
        verifyNoInteractions(calculator);
    }
}