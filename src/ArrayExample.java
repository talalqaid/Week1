public class ArrayExample {
    public static void main(String[] args) {

        int[] myNumbers = {10, 20, 30, 40, 50};

        int[] yourNumbers = new int[10];

        System.out.println(myNumbers[2]);

        yourNumbers[2] = 100;

        System.out.println(yourNumbers[2]);
        System.out.println(yourNumbers[3]);

        String[] myStrings = new String[3];

        System.out.println(myStrings[1]);
    }
}