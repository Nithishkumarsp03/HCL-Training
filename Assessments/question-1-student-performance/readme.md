# Student Performance Analytics and Management System

## 1. Project Structure

```text
question-1-student-performance/
├── src/
│   ├── Student.java
│   └── StudentPerformanceApp.java
├── README.md
└── tasks.md
```

## 2. Implementation

### Student.java

Implemented the `Student` class with the following attributes:

- `studentId` – Unique student ID.
- `studentName` – Student name.
- `department` – Department name.
- `semester` – Current semester.
- `subject1Marks` – First subject marks.
- `subject2Marks` – Second subject marks.
- `subject3Marks` – Third subject marks.

**Methods implemented:**

- Constructor to initialize student details.
- `validateMarks()` to validate marks between 0 and 100.
- Getter methods to access student properties.
- `getTotalMarks()` to calculate total marks.
- `getPercentage()` to calculate percentage.
- `toString()` to display formatted student information.

All fields are `private final` to prevent modification after object creation.

### StudentPerformanceApp.java

Created the main application class containing 10 student records using `List.of()`.

The following operations are implemented:

| Method | Implementation |
|---|---|
| `displayAllStudents()` | Uses `forEach()` and `System.out::println` to display records. |
| `filterHighPerformers()` | Uses `Predicate<Student>` and Stream `filter()` to find students scoring above 75%. |
| `calculateOverallAverage()` | Uses `mapToDouble()` and `average()` to calculate average percentage. |
| `findTopper()` | Uses `max()` and `Comparator.comparingDouble()` to identify the highest scorer. |
| `groupByDepartment()` | Uses `Collectors.groupingBy()` to group students by department. |
| `sortStudentsByMarks()` | Uses `sorted()` and a reversed `Comparator` to rank students. |
| `findStudentById()` | Uses `filter()`, `findFirst()`, and `Optional` to search for students. |
| `generateAsyncDepartmentReport()` | Uses `CompletableFuture.supplyAsync()` to generate department-wise statistics asynchronously. |

## 3. Java Features Used

### Functional Programming

```java
Predicate<Student> highPerformer =
        student -> student.getPercentage() > 75;
```

### Streams API

```java
students.stream()
        .filter(highPerformer)
        .forEach(System.out::println);
```

### Average Calculation

```java
double average = students.stream()
        .mapToDouble(Student::getPercentage)
        .average()
        .orElse(0.0);
```

### Highest Scorer

```java
Optional<Student> topper = students.stream()
        .max(Comparator.comparingDouble(Student::getTotalMarks));
```

### Department Grouping

```java
Map<String, List<Student>> groups =
        students.stream()
                .collect(Collectors.groupingBy(
                        Student::getDepartment
                ));
```

### Sorting

```java
students.stream()
        .sorted(
                Comparator.comparingDouble(Student::getTotalMarks)
                        .reversed()
        )
        .forEach(System.out::println);
```

### Optional Handling

```java
student.ifPresentOrElse(
        System.out::println,
        () -> System.out.println("Student not found!")
);
```

### Asynchronous Report Generation

```java
CompletableFuture<Map<String, List<Student>>> reportFuture =
        CompletableFuture.supplyAsync(() ->
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment
                        ))
        );
```

The generated report is retrieved using `get()` and processed to calculate:

- Total students per department.
- Average percentage per department.
- Highest total marks per department.
- Student performance details.

## 4. Execution

**Prerequisite:** Java 17 or later.

Navigate to the source directory:

```powershell
cd src
```

Compile:

```powershell
javac Student.java StudentPerformanceApp.java
```

Execute:

```powershell
java StudentPerformanceApp
```

## 5. Expected Output Sections

```text
===== STUDENT PERFORMANCE ANALYTICS =====

--- ALL STUDENTS ---

--- STUDENTS ABOVE 75% ---

Overall Student Average: ...

--- TOPPER ---

--- DEPARTMENT-WISE STUDENTS ---

--- STUDENTS RANKED BY TOTAL MARKS ---

--- SEARCH STUDENT ---

--- ASYNC DEPARTMENT PERFORMANCE REPORT ---

===== APPLICATION COMPLETED =====
```