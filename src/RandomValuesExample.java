import java.util.Random;

public class RandomValuesExample {
    public static void main(String[] args) {

        Random random = new Random();

        int randomDigit1 = random.nextInt(10);
        int randomDigit2 = random.nextInt(10);
        int randomDigit3 = random.nextInt(10);

        System.out.printf(
                "My randomly selected digits are %d %d %d%n",
                randomDigit1,
                randomDigit2,
                randomDigit3
        );
    }
}