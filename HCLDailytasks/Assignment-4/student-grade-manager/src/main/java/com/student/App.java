
package com.student;

public class App {

    public double calculateAverage(int totalMarks, int studentCount) {

        // Intentionally introduced logical defect:
        double average = totalMarks / studentCount;

        return average;
    }

    public String getGrade(double marks) {

        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 50) {
            return "C";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {

        App app = new App();

        int totalMarks = 151;
        int studentCount = 2;

        double average =
                app.calculateAverage(totalMarks, studentCount);

        System.out.println("Average Marks: " + average);
        System.out.println("Grade: " + app.getGrade(average));
    }
}
