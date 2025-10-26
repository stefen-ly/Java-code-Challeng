package co.istad.ex4;

import java.text.DecimalFormat;

public class FindGrade {
    float dsa;
    float java;
    float cpp;

    String name;
    String uuid;
    DecimalFormat df = new DecimalFormat("0.00");

    public FindGrade(float dsa, float java, float cpp, String name, String uuid) {
        this.dsa = dsa;
        this.java = java;
        this.cpp = cpp;
        this.name = name;
        this.uuid = uuid;
    }

    public float totalScore() {
        return dsa + java + cpp;
    }

    public float avgScore() {
        return (dsa + java + cpp) / 3;
    }

    public String findGrade() {
        float avg = avgScore();
        if (avg >= 90) return "A";
        else if (avg >= 80) return   "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return   "D";
        else if (avg >= 50) return  "E";
        else return "F";
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("UUID: " + uuid);
        System.out.println("Total score: " + df.format(totalScore()));
        System.out.println("Avg score: " + df.format(avgScore()));
        System.out.println("Grade: " + findGrade());
    }
}
