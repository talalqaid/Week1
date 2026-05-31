import java.util.Random;

public class TownChallengeBasic {
    public static void main(String[] args) {

        String[] towns = {
                "Banbridge",
                "Ballymena",
                "Belfast",
                "Newry",
                "Coleraine",
                "Enniskillen",
                "Lurgan",
                "Portadown"
        };

        Random random = new Random();

        int score1 = random.nextInt(10);
        int score2 = random.nextInt(10);
        System.out.println(towns[0] + " " + score1 + " " + towns[1] + " " + score2);

        score1 = random.nextInt(10);
        score2 = random.nextInt(10);
        System.out.println(towns[2] + " " + score1 + " " + towns[3] + " " + score2);

        score1 = random.nextInt(10);
        score2 = random.nextInt(10);
        System.out.println(towns[4] + " " + score1 + " " + towns[5] + " " + score2);

        score1 = random.nextInt(10);
        score2 = random.nextInt(10);
        System.out.println(towns[6] + " " + score1 + " " + towns[7] + " " + score2);
    }
}