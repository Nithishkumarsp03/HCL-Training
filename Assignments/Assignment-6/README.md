# Assignment 6 – Student Management REST API

## 1. Project Structure

```text
student-management-api/
├── src/main/java/com/get/student/
│   ├── StudentManagementApplication.java
│   ├── controller/
│   │   └── StudentController.java
│   ├── service/
│   │   └── StudentService.java
│   ├── repository/
│   │   └── StudentRepository.java
│   ├── entity/
│   │   └── Student.java
│   ├── dto/
│   │   ├── StudentRequest.java
│   │   ├── StudentResponse.java
│   │   └── StudentPatchRequest.java
│   └── exception/
│       ├── StudentNotFoundException.java
│       ├── DuplicateEmailException.java
│       ├── ApiError.java
│       └── GlobalExceptionHandler.java
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

## 2. Technologies Used

- Java 17
- Spring Boot 3.5
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Jakarta Bean Validation
- OpenAPI / Swagger UI
- Maven

## 3. Architecture Implementation

### Controller Layer

Implemented `StudentController` using `@RestController` and `@RequestMapping`.

Responsibilities:
- Handle HTTP requests.
- Receive request DTOs.
- Apply request validation using `@Valid`.
- Return appropriate HTTP status codes and response DTOs.
- Delegate business operations to the service layer.

### Service Layer

Implemented `StudentService` using `@Service`.

Responsibilities:
- Implement student CRUD operations.
- Perform student existence checks.
- Check for duplicate email addresses.
- Convert entities into response DTOs.
- Handle partial updates.

### Repository Layer

Implemented `StudentRepository` using `JpaRepository<Student, Long>`.

Responsibilities:
- Save student records.
- Retrieve all students.
- Find students by ID.
- Delete student records.
- Check whether an email already exists.

### Entity Layer

Implemented `Student` using `@Entity` and `@Table`.

Fields:
- id
- name
- email
- department
- semester
- marks

The ID is generated automatically using `GenerationType.IDENTITY`.

### DTO Layer

Implemented separate request and response DTOs.

- `StudentRequest`: Validates complete student creation and update requests.
- `StudentResponse`: Defines the data returned by the API.
- `StudentPatchRequest`: Supports partial student updates.

### Exception Handling

Implemented `GlobalExceptionHandler` using `@RestControllerAdvice`.

Handled exceptions:
- StudentNotFoundException – 404 Not Found.
- DuplicateEmailException – 409 Conflict.
- MethodArgumentNotValidException – 400 Bad Request.
- IllegalArgumentException – 400 Bad Request.
- DataIntegrityViolationException – 409 Conflict.
- Unexpected exceptions – 500 Internal Server Error.

## 4. REST Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/students` | Retrieve all students |
| GET | `/api/students/{id}` | Retrieve student by ID |
| POST | `/api/students` | Create a student |
| PUT | `/api/students/{id}` | Update complete student details |
| PATCH | `/api/students/{id}` | Update selected student fields |
| DELETE | `/api/students/{id}` | Delete a student |

## 5. Validation Implementation

Used Jakarta Bean Validation annotations:

- `@NotBlank` – Prevents empty names, emails, and departments.
- `@Email` – Validates email format.
- `@Size` – Restricts string length.
- `@NotNull` – Ensures required values are provided.
- `@Min` and `@Max` – Validates semester range.
- `@DecimalMin` and `@DecimalMax` – Validates marks between 0 and 100.

Controller methods use `@Valid` to trigger validation.

## 6. OpenAPI Documentation

Integrated `springdoc-openapi-starter-webmvc-ui`.

Swagger UI:
`http://localhost:8080/swagger-ui.html`

OpenAPI JSON:
`http://localhost:8080/v3/api-docs`

API endpoints can be inspected and executed directly from Swagger UI.

## 7. Database Configuration

Database: `student_management_db`

Configured MySQL connection in `application.properties`.

Hibernate automatically creates or updates the student table based on the entity configuration.

## 8. Execution

Prerequisites:
- Java 17 or later
- Maven
- MySQL Server

Create the database:

```sql
CREATE DATABASE student_management_db;
```

Navigate to the project directory:

```bash
cd student-management-api
```

Build:

```bash
mvn clean install
```

Run:

```bash
mvn spring-boot:run
```

## 9. Testing

Tested the following operations using Swagger UI:

1. Create a student.
2. Retrieve all students.
3. Retrieve a student by ID.
4. Update student details using PUT.
5. Partially update student details using PATCH.
6. Validate invalid request data.
7. Handle unavailable student records.
8. Delete a student.

## 10. Conclusion

Implemented a layered Spring Boot REST API with separate controller, service, repository, entity, DTO, and exception responsibilities. Integrated MySQL persistence, Bean Validation, centralized exception handling, and OpenAPI documentation.