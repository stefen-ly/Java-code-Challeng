package co.istad.ex1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        ExpireProduct p1 = new ExpireProduct("Milk", "P001", LocalDate.of(2025, 10, 4));
        ExpireProduct p2 = new ExpireProduct("Juice", "P002", LocalDate.of(2025, 10, 10));
        ExpireProduct p3 = new ExpireProduct("Orange", "P003", LocalDate.of(2025, 10, 6));

        p1.isProductExpired();
        p2.isProductExpired();
        p3.isProductExpired();
    }
}
