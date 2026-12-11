
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentPerformanceApp {

    // Immutable student collection
    private static final List<Student> students = List.of(

            new Student(101, "Arun", "CSE", 5, 90, 85, 95),
            new Student(102, "Priya", "ECE", 5, 78, 82, 88),
            new Student(103, "Rahul", "CSE", 5, 65, 70, 72),
            new Student(104, "Sneha", "IT", 5, 92, 96, 94),
            new Student(105, "Karthik", "ECE", 5, 55, 60, 68),
            new Student(106, "Divya", "IT", 5, 88, 90, 91),
            new Student(107, "Vijay", "CSE", 5, 75, 80, 78),
            new Student(108, "Meena", "EEE", 5, 82, 85, 87),
            new Student(109, "Ajay", "EEE", 5, 60, 65, 70),
            new Student(110, "Nisha", "IT", 5, 95, 93, 98)

    );

    public static void main(String[] args)
            throws ExecutionException, InterruptedException {

        System.out.println("\n===== STUDENT PERFORMANCE ANALYTICS =====");

        // 1. Display all students
        displayAllStudents();

        // 2. Filter students scoring above 75%
        filterHighPerformers();

        // 3. Calculate overall average
        calculateOverallAverage();

        // 4. Find highest scorer
        findTopper();

        // 5. Group students by department
        groupByDepartment();

        // 6. Sort students by total marks
        sortStudentsByMarks();

        // 7. Find student using Optional
        findStudentById(105);
        findStudentById(999);

        // 8. Generate asynchronous department report
        generateAsyncDepartmentReport();

        System.out.println("\n===== APPLICATION COMPLETED =====");
    }

    // 1. Display all student details
    private static void displayAllStudents() {

        System.out.println("\n--- ALL STUDENTS ---");

        students.forEach(System.out::println);
    }

    // 2. Filter students scoring above 75%
    private static void filterHighPerformers() {

        System.out.println("\n--- STUDENTS ABOVE 75% ---");

        Predicate<Student> highPerformer =
                student -> student.getPercentage() > 75;

        students.stream()
                .filter(highPerformer)
                .forEach(System.out::println);
    }

    // 3. Calculate average marks
    private static void calculateOverallAverage() {

        double average = students.stream()
                .mapToDouble(Student::getPercentage)
                .average()
                .orElse(0.0);

        System.out.printf(
                "\nOverall Student Average: %.2f%%%n",
                average
        );
    }

    // 4. Identify student with highest total marks
    private static void findTopper() {

        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(Student::getTotalMarks));

        System.out.println("\n--- TOPPER ---");

        topper.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("No student records available")
        );
    }

    // 5. Group students by department
    private static void groupByDepartment() {

        System.out.println("\n--- DEPARTMENT-WISE STUDENTS ---");

        Map<String, List<Student>> departmentGroups =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment
                        ));

        departmentGroups.forEach((department, studentList) -> {

            System.out.println("\nDepartment: " + department);

            studentList.forEach(System.out::println);
        });
    }

    // 6. Sort students based on total marks
    private static void sortStudentsByMarks() {

        System.out.println("\n--- STUDENTS RANKED BY TOTAL MARKS ---");

        students.stream()
                .sorted(
                        Comparator.comparingDouble(
                                Student::getTotalMarks
                        ).reversed()
                )
                .forEach(System.out::println);
    }

    // 7. Find student using Optional
    private static void findStudentById(int studentId) {

        Optional<Student> student = students.stream()
                .filter(s -> s.getStudentId() == studentId)
                .findFirst();

        System.out.println("\n--- SEARCH STUDENT: " + studentId + " ---");

        student.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Student not found!")
        );
    }

    // 8. Generate department-wise asynchronous report
    private static void generateAsyncDepartmentReport()
            throws ExecutionException, InterruptedException {

        System.out.println("\n--- ASYNC DEPARTMENT PERFORMANCE REPORT ---");

        CompletableFuture<Map<String, List<Student>>> reportFuture =
                CompletableFuture.supplyAsync(() ->

                        students.stream()
                                .collect(Collectors.groupingBy(
                                        Student::getDepartment
                                ))

                );

        // Wait for the asynchronous report to finish
        Map<String, List<Student>> report = reportFuture.get();

        report.forEach((department, studentList) -> {

            double average = studentList.stream()
                    .mapToDouble(Student::getPercentage)
                    .average()
                    .orElse(0.0);

            double highest = studentList.stream()
                    .mapToDouble(Student::getTotalMarks)
                    .max()
                    .orElse(0.0);

            System.out.println("\nDepartment: " + department);
            System.out.println("Total Students: " + studentList.size());

            System.out.printf("Average Percentage: %.2f%%%n", average);

            System.out.printf("Highest Total Marks: %.2f/300%n", highest);

            System.out.println("Students:");

            studentList.forEach(student ->
                    System.out.printf(
                            "  %-12s | %.2f%%%n",
                            student.getStudentName(),
                            student.getPercentage()
                    )
            );
        });
    }
}
