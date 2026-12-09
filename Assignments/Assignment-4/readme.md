# Assignment 4 – Maven, IDE, and Debugging

## Problem Statement
Create a Maven-based Java project using the standard directory structure, add an external dependency, execute Maven lifecycle phases, debug a logical defect using IDE debugging tools, and analyze a Java stack trace.

## Approach
1. Created a Maven project using the standard directory structure.
2. Added JUnit 5 as an external dependency for automated testing.
3. Implemented a Student Grade Management application.
4. Created unit tests to validate average calculation and grade generation.
5. Executed Maven compile, test, and package phases.
6. Introduced an integer-division defect and identified it using breakpoints and variable inspection.
7. Corrected the defect using type casting.
8. Created and analyzed a NullPointerException stack trace.

## Implementation

**Technologies:**
- Java 17
- Apache Maven
- JUnit 5
- IntelliJ IDEA / VS Code

**Main Components:**
- `App.java` – Student average and grade calculation.
- `AppTest.java` – Automated unit tests.
- `StudentService.java` – Stack trace demonstration.
- `pom.xml` – Maven configuration and dependency management.

## Output and Test Evidence

Attach screenshots showing:

1. Maven project structure.
2. JUnit dependency configuration.
3. Successful Maven compile.
4. Successful Maven test.
5. Successful Maven package.
6. IDE breakpoint and variable inspection.
7. Stack trace and corrected implementation.

## Debugging Report

**Defect:** Incorrect average calculation caused by integer division.

**Original expression:**
```java
double average = totalMarks / studentCount;
```

**Corrected expression:**
```java
double average = (double) totalMarks / studentCount;
```

**Result:** The calculation now preserves decimal values and produces the expected average.

## Stack Trace Analysis

- Exception: NullPointerException
- Cause: Attempting to invoke a method on a null reference.
- Location: StudentService.java
- Resolution: Validate the retrieved student before accessing its methods.

## Learning Reflection

Through this assignment, I learned how Maven manages Java project dependencies and build lifecycles. I understood how JUnit helps automate testing and how breakpoints and variable inspection help identify logical defects. I also learned to read Java stack traces, locate the source of exceptions, and apply appropriate corrections.