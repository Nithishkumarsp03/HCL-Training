import java.util.*;

public class Student {
    private final int id;
    private String name;
    private int age;
    private final List<String> subjects;

    public Student(int id, String name, int age, List<String> subjects) {
        if (id <= 0 || age <= 0)
            throw new IllegalArgumentException("Invalid ID or age");

        this.id = id;
        setName(name);
        this.age = age;
        this.subjects = new ArrayList<>(
                Objects.requireNonNull(subjects)
        );
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Invalid name");

        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public List<String> getSubjects() {
        return Collections.unmodifiableList(subjects);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;

        Student other = (Student) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Student{id=" + id +
                ", name='" + name +
                "', age=" + age +
                ", subjects=" + subjects + "}";
    }
}