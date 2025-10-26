package co.istad.ex2;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Employee {
    String name;
    LocalDate dob;
    double salary;
    double bonus;

    public Employee(String name, LocalDate dob, double salary, double bonus) {
        this.name = name;
        this.dob = dob;
        this.salary = salary;
        this.bonus = bonus;
    }

    public int getAge(){
        return (int) ChronoUnit.YEARS.between(dob, LocalDate.now());
    }

    public boolean isAgeUnder18(){
        return getAge() < 18;
    }

    public void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + getAge());
        System.out.println("Dob: " + dob);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);

        if(isAgeUnder18()){
            System.out.println("This Employee is an Age under 18 year old.");
        }
        else {
            System.out.println("This Employee is 18 year old.");
        }
        System.out.println("-------------------------------");
    }


}
