
package com.get.student.service;

import com.get.student.dto.*;
import com.get.student.entity.Student;
import com.get.student.exception.*;
import com.get.student.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Convert entity to response DTO
    private StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getDepartment(),
                student.getSemester(),
                student.getMarks()
        );
    }

    // GET: All students
    public List<StudentResponse> getAllStudents() {

        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // GET: Student by ID
    public StudentResponse getStudentById(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        return toResponse(student);
    }

    // POST: Create student
    public StudentResponse createStudent(StudentRequest request) {

        if (repository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }

        Student student = new Student(
                request.name().trim(),
                request.email().trim(),
                request.department().trim(),
                request.semester(),
                request.marks()
        );

        Student savedStudent = repository.save(student);

        return toResponse(savedStudent);
    }

    // PUT: Replace all editable student fields
    public StudentResponse updateStudent(
            Long id,
            StudentRequest request
    ) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        if (!student.getEmail().equalsIgnoreCase(request.email())
                && repository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }

        student.setName(request.name().trim());
        student.setEmail(request.email().trim());
        student.setDepartment(request.department().trim());
        student.setSemester(request.semester());
        student.setMarks(request.marks());

        return toResponse(repository.save(student));
    }

    // PATCH: Update only supplied fields
    public StudentResponse patchStudent(
            Long id,
            StudentPatchRequest request
    ) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        if (request.name() != null) {
            if (request.name().isBlank()) {
                throw new IllegalArgumentException(
                        "Student name cannot be blank"
                );
            }
            student.setName(request.name().trim());
        }

        if (request.email() != null) {
            String email = request.email().trim();

            if (email.isBlank()) {
                throw new IllegalArgumentException(
                        "Email cannot be blank"
                );
            }

            if (!student.getEmail().equalsIgnoreCase(email)
                    && repository.existsByEmail(email)) {
                throw new DuplicateEmailException(email);
            }

            student.setEmail(email);
        }

        if (request.department() != null) {
            if (request.department().isBlank()) {
                throw new IllegalArgumentException(
                        "Department cannot be blank"
                );
            }
            student.setDepartment(request.department().trim());
        }

        if (request.semester() != null) {
            student.setSemester(request.semester());
        }

        if (request.marks() != null) {
            student.setMarks(request.marks());
        }

        return toResponse(repository.save(student));
    }

    // DELETE: Remove student
    public void deleteStudent(Long id) {

        if (!repository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }

        repository.deleteById(id);
    }
}
