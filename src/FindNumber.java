import java.util.Scanner;

public class FindNumber {
    int number;

    public int findOdd(int number) {
        if (number % 2 == 0) {
            return 1;
        }
        return -1;
    }
    public int findEven(int number) {
        if (number % 2 != 0) {
            return 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        FindNumber obj = new FindNumber();
        System.out.print("Enter number: ");
        int number = input.nextInt();
        obj.findOdd(number);
        obj.findEven(number);
        input.close();
    }
}
