import java.util.Scanner;

public class IfElseStatementExample {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Please enter a number > ");
        int value = keyboard.nextInt();

        if (value % 2 == 0) {
            System.out.printf("%d is an even number.%n", value);
        } else {
            System.out.printf("%d is an odd number.%n", value);
        }

        keyboard.close();
    }
}