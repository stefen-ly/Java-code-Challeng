package co.istad.ex2;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Leanghom", LocalDate.of(2010, 5, 10), 5000, 500);
        Employee e2 = new Employee("Davin", LocalDate.of(2000, 8, 20), 7000, 700);

        e1.displayInfo();
        e2.displayInfo();
    }
}
