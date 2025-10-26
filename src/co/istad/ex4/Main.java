package co.istad.ex4;

import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
        FindGrade []student = {
                new FindGrade(85f, 90f, 78f, "Ally", "S001"),
                new FindGrade(92f, 88f, 95f, "Jimmy", "S002"),
                new FindGrade(45f, 40f, 48f, "Dara", "S003")
        };

        for (FindGrade s : student) {
            s.displayInfo();
        }
    }
}
