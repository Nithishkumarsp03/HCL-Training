
import java.util.*;
import java.util.stream.*;

public class Assignment2 {

    public static void main(String[] args) {

        List<Student> students = List.of(
                new Student(101, "Arun", 85),
                new Student(102, "Bala", 45),
                new Student(103, "Charan", 72),
                new Student(104, "David", 38),
                new Student(105, "Ezhil", 90),
                new Student(106, "Farhan", 55),
                new Student(107, "Gokul", 49),
                new Student(108, "Hari", 67),
                new Student(109, "Imran", 30),
                new Student(110, "Jeeva", 78)
        );

        // Stream: Count passed students
        long passedCount = students.stream()
                .filter(Student::isPassed)
                .count();

        // Stream: Find highest mark
        double highestMark = students.stream()
                .mapToDouble(Student::marks)
                .max()
                .orElse(0);

        // Stream: Calculate average
        double averageMark = students.stream()
                .mapToDouble(Student::marks)
                .average()
                .orElse(0);

        // Optional: Search student safely
        Optional<Student> result = students.stream()
                .filter(s -> s.studentId() == 105)
                .findFirst();

        System.out.println("Student Search:");

        result.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Student not found")
        );

        // Switch expression: Assign grades
        System.out.println("\nStudent Grades:");

        students.forEach(student ->
                System.out.println(
                        student.name() + " : " + student.getGrade()
                )
        );

        // Text block: Generate report
        String report = """
                ===== STUDENT PERFORMANCE REPORT =====
                Total Students : %d
                Passed Students: %d
                Failed Students: %d
                Highest Mark   : %.2f
                Average Mark   : %.2f
                ======================================
                """.formatted(
                students.size(),
                passedCount,
                students.size() - passedCount,
                highestMark,
                averageMark
        );

        System.out.println("\n" + report);
    }
}
