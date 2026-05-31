public class SwitchStatementExample {
    public static void main(String[] args) {

        int season = 10;

        switch (season) {
            case 0:
                System.out.println("Season is Spring");
                break;

            case 1:
                System.out.println("Season is Summer");
                break;

            case 2:
                System.out.println("Season is Autumn");
                break;

            case 3:
                System.out.println("Season is Winter");
                break;

            default:
                System.out.println("Invalid season value");
        }
    }
}