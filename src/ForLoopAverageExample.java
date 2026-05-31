import java.util.Scanner;

public class ForLoopAverageExample {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        double marks = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.printf("Enter mark for module %d > ", i);
            marks = marks + keyboard.nextInt();
        }

        System.out.printf("Average mark is %.1f%%%n", marks / 6);

        keyboard.close();
    }
}