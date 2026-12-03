
public record Student(int studentId, String name, double marks) {

    public boolean isPassed() {
        return marks >= 50;
    }

    public String getGrade() {
        return switch ((int) marks / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            case 5 -> "E";
            default -> "F";
        };
    }
}
