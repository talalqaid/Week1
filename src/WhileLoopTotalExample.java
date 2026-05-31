import java.util.Scanner;

public class WhileLoopTotalExample {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        int mark;
        int total = 0;

        System.out.print("Enter score or a negative number to exit > ");
        mark = keyboard.nextInt();

        while (mark >= 0) {
            total = total + mark;

            System.out.print("Enter score or a negative number to exit > ");
            mark = keyboard.nextInt();
        }

        System.out.printf("Total score is %d%n", total);

        keyboard.close();
    }
}