public class Student {

    private int id;
    private String name = "Arun Kumar";
    private double marks;
    private String email;

    public Student(int id, String name, double marks, String email) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.email = email;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        Student student = new Student(101, "Arun", 85.5);
        student.displayDetails();
    }

    public void displayEmail() {
        System.out.println("Email: " + email);
    }
}