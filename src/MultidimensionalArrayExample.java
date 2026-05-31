public class MultidimensionalArrayExample {
    public static void main(String[] args) {

        int[][] myNumbers = {
                {10, 20},
                {30, 40},
                {50, 60}
        };

        int[][] yourNumbers = new int[10][4];

        System.out.println(myNumbers[1][0]);

        yourNumbers[7][2] = 100;

        System.out.println(yourNumbers[7][2]);
        System.out.println(yourNumbers[8][2]);
    }
}