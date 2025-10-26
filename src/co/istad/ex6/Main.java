package co.istad.ex6;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Book[] books = {
                new Book("B001", "Java Basics", 10, LocalDate.of(2025, 10, 1)),
                new Book("B002", "Python Intro", 0, LocalDate.of(2025, 10, 5)),
                new Book("B003", "C++ Advanced", 5, LocalDate.of(2025, 10, 10))
        };

        for (Book b : books) {
            b.display();
        }
    }
}

