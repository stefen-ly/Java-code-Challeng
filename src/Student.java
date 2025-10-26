import java.util.Scanner;

public class Student {

    // Fields
    private float math, khmer, biology;

    // Constructor
    public Student(float math, float khmer, float biology) {
        this.math = math;
        this.khmer = khmer;
        this.biology = biology;
    }

    // Calculate total score
    public double totalScore() {
        return math + khmer + biology;
    }

    // Calculate average score
    public double average() {
        return totalScore() / 3.0;
    }

    // Determine grade based on average
    public String getGrade() {
        double avg = average();

        if (avg >= 90 && avg <= 100) {
            return "A";
        } else if (avg >= 80) {
            return "B";
        } else if (avg >= 70) {
            return "C";
        } else if (avg >= 60) {
            return "D";
        } else if (avg >= 50) {
            return "E";
        } else {
            return "F";
        }
    }

    // Display student result
    public void displayResult() {
        System.out.println("\n==============================");
        System.out.printf("Total Score: %.2f\n", totalScore());
        System.out.printf("Average: %.2f\n", average());
        System.out.println("Grade: " + getGrade());
        System.out.println("==============================");
    }

    // Main method for testing
    public static void main(String[] args) {
        Student student = new Student(12.5f, 12.5f, 12.5f);
        Student student2 = new Student(50, 50, 50);
        student.displayResult();
        student2.displayResult();
    }

}
