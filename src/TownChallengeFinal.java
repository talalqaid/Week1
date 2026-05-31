import java.util.Random;

public class TownChallengeFinal {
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

        int homeWins = 0;
        int awayWins = 0;
        int draws = 0;

        for (int i = 0; i < towns.length; i += 2) {

            int homeScore = random.nextInt(10);
            int awayScore = random.nextInt(10);

            System.out.println(
                    towns[i] + " " + homeScore + " " +
                            towns[i + 1] + " " + awayScore
            );

            if (homeScore > awayScore) {
                homeWins++;
            } else if (homeScore < awayScore) {
                awayWins++;
            } else {
                draws++;
            }
        }

        System.out.println(
                "Homes " + homeWins +
                        ", Draws " + draws +
                        ", Aways " + awayWins
        );
    }
}