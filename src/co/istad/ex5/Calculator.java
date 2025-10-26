package co.istad.ex5;

public class Calculator {
    double x, y;
    char op;

    public Calculator(double x, double y, char op) {
        this.x = x;
        this.y = y;
        this.op = op;
    }

    public double calculate() {
        double result = 0;

        switch (op) {
            case '+' -> result = x + y;
            case '-' -> result = x - y;
            case '*' -> result = x * y;
            case '/' -> {
                if (y == 0) {
                    System.out.println("Error: Division by zero!");
                    return Double.NaN;
                } else {
                    result = x / y;
                }
            }
            default -> System.out.println("Invalid operator!");
        }

        return result;
    }

    public void displayResult() {
        System.out.println(x + " " + op + " " + y + " = " + calculate());
    }

}
