
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class Assignment1 {

    public static void main(String[] args) {

        // Store at least 10 students
        List<Student> students = Arrays.asList(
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

        // Predicate: Filter students who scored 50 or above
        Predicate<Student> passed = student ->
                student.getMarks() >= 50;

        // Function: Convert student into display string
        Function<Student, String> display = student ->
                "ID: " + student.getStudentId()
                        + " | Name: " + student.getName()
                        + " | Marks: " + student.getMarks();

        // Consumer: Print the result
        Consumer<String> print = System.out::println;

        System.out.println("Passed Students:");

        students.stream()
                .filter(passed)
                .map(display)
                .forEach(print);

        // Collect and display count
        long passCount = students.stream()
                .filter(passed)
                .count();

        System.out.println("\nTotal Passed: " + passCount);
    }
}
