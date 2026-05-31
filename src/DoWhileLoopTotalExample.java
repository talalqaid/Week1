import java.util.Scanner;

public class DoWhileLoopTotalExample {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        int mark = 0;
        int total = 0;

        do {
            total = total + mark;

            System.out.print("Enter score or a negative number to exit > ");
            mark = keyboard.nextInt();

        } while (mark >= 0);

        System.out.printf("Total score is %d%n", total);

        keyboard.close();
    }
}