package co.istad.ex5;

public class Main {
    public static void main(String[] args) {
        Calculator c1 = new Calculator(10, 5, '+');
        Calculator c2 = new Calculator(8, 0, '/');
        Calculator c3 = new Calculator(6, 3, '*');

        c1.displayResult();
        c2.displayResult();
        c3.displayResult();
    }
}
