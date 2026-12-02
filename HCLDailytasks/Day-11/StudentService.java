import java.util.*;

public class StudentService {

    private final Map<Integer, Student> students = new HashMap<>();

    // Add student
    public void addStudent(Student student) {
        Objects.requireNonNull(student, "Student cannot be null");

        if (students.containsKey(student.getId())) {
            throw new IllegalArgumentException("Duplicate student ID");
        }

        students.put(student.getId(), student);
    }

    // Find student
    public Student findStudent(int id) {
        Student student = students.get(id);

        if (student == null) {
            throw new NoSuchElementException("Student not found");
        }

        return student;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(
                new ArrayList<>(students.values())
        );
    }

    // Update student
    public void updateStudent(int id, String name) {
        Student student = findStudent(id);
        student.setName(name);
    }

    // Delete student
    public void deleteStudent(int id) {
        if (students.remove(id) == null) {
            throw new NoSuchElementException("Student not found");
        }
    }

    // Display students
    public void displayStudents() {
        for (Student student : students.values()) {
            System.out.println(student);
        }
    }
}