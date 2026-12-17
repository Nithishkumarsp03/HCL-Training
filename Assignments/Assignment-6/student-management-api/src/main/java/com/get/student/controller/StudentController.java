
package com.get.student.controller;

import com.get.student.dto.*;
import com.get.student.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student Management",
        description = "APIs for managing student records")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // GET all students
    @GetMapping
    @Operation(summary = "Get all students")
    public ResponseEntity<List<StudentResponse>> getAllStudents() {

        return ResponseEntity.ok(service.getAllStudents());
    }

    // GET student by ID
    @GetMapping("/{id}")
    @Operation(summary = "Get student by ID")
    public ResponseEntity<StudentResponse> getStudentById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(service.getStudentById(id));
    }

    // POST create student
    @PostMapping
    @Operation(summary = "Create a new student")
    public ResponseEntity<StudentResponse> createStudent(
            @Valid @RequestBody StudentRequest request
    ) {

        StudentResponse response = service.createStudent(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // PUT update complete student
    @PutMapping("/{id}")
    @Operation(summary = "Update all student fields")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequest request
    ) {

        return ResponseEntity.ok(
                service.updateStudent(id, request)
        );
    }

    // PATCH update selected fields
    @PatchMapping("/{id}")
    @Operation(summary = "Partially update a student")
    public ResponseEntity<StudentResponse> patchStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentPatchRequest request
    ) {

        return ResponseEntity.ok(
                service.patchStudent(id, request)
        );
    }

    // DELETE student
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a student")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Long id
    ) {

        service.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }
}
