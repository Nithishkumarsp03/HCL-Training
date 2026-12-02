import java.util.*;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        // Create students
        Student s1 = new Student(
                101, "Arun", 21,
                Arrays.asList("Java", "SQL")
        );

        Student s2 = new Student(
                102, "Rahul", 22,
                Arrays.asList("Python", "AI")
        );

        // Add
        service.addStudent(s1);
        service.addStudent(s2);

        System.out.println("All Students:");
        service.displayStudents();

        // Search
        System.out.println("\nSearching Student:");
        System.out.println(service.findStudent(101));

        // Update
        service.updateStudent(101, "Arun Kumar");

        System.out.println("\nAfter Update:");
        service.displayStudents();

        // Delete
        service.deleteStudent(102);

        System.out.println("\nAfter Delete:");
        service.displayStudents();

        // Duplicate ID testing
        try {
            service.addStudent(s1);
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }

        // Null testing
        try {
            service.addStudent(null);
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}