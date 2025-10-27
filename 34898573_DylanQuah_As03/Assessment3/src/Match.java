import java.util.ArrayList;
import java.util.Random;

/**
 * The Match class runs a football match between two teams.
 * It keeps track of the scores, the time goals were scored, and the winner of the match.
 */
public class Match {
    private final Team team1;
    private final Team team2;
    private int scoreTeam1;
    private int scoreTeam2;
    private ArrayList<Integer> timeScored_Team1;
    private ArrayList<Integer> timeScored_Team2;
    private boolean isPenaltyShootout = false;
    private Team winner;

    /**
     * Constructor to initialize the teams and scores.
     *
     * @param team1 the first team
     * @param team2 the second team
     */
    public Match(Team team1, Team team2) {
        this.team1 = team1;
        this.team2 = team2;
        this.scoreTeam1 = 0;
        this.scoreTeam2 = 0;
    }

    /**
     * Getter method to return the winner of the match.
     *
     * @return the winning team
     */
    public Team getWinner() {
        return winner;
    }

    /**
     * Method to simulate playing the game.
     * It updates the scores, determines the winner, and outputs the match result.
     */
    public void playGame() {
        Random random = new Random();
        final int gameTime = 90; // 90 minutes

        timeScored_Team1 = new ArrayList<>();
        timeScored_Team2 = new ArrayList<>();

        // Loop through each minute of the game
        for (int minute = 1; minute <= gameTime; minute++) {
            // Calculate the probability of scoring for each team every 5 minutes
            if (minute % 5 == 0) {
                int team1Chance = team1.setProbability();
                int team2Chance = team2.setProbability();

                // Check if team 1 scores
                if (random.nextInt(100) < team1Chance) {
                    scoreTeam1++;
                    timeScored_Team1.add(minute);
                    team1.scoreGoal();
                }

                // Check if team 2 scores
                if (random.nextInt(100) < team2Chance) {
                    scoreTeam2++;
                    timeScored_Team2.add(minute);
                    team2.scoreGoal();
                }
            }
        }

        // Update goals for, goals against, and goal difference for each team
        team1.setGoalsFor(scoreTeam1);
        team1.setGoalsAgainst(scoreTeam2);
        team1.setGoalDifference();

        team2.setGoalsFor(scoreTeam2);
        team2.setGoalsAgainst(scoreTeam1);
        team2.setGoalDifference();

        // Determine the winner or if the match goes to penalty shootout
        if (scoreTeam1 == scoreTeam2) {
            isPenaltyShootout = true;
            int shootoutScoreTeam1 = random.nextInt(100);
            int shootoutScoreTeam2 = random.nextInt(100);
            if (shootoutScoreTeam1 > shootoutScoreTeam2) {
                winner = team1;
            } else {
                winner = team2;
            }
        } else {
            winner = (scoreTeam1 > scoreTeam2) ? team1 : team2;
            // Swap rankings if the lower-ranked team wins
            if (winner == team2 && team2.getRanking() > team1.getRanking()) {
                int tempRanking = team1.getRanking();
                team1.setRanking(team2.getRanking());
                team2.setRanking(tempRanking);
            }
        }

        // Print the match result
        printMatchResult();
    }

    /**
     * Method to print the match result, including the scores and the winner.
     */
    private void printMatchResult() {
        System.out.println(team1.getCountryName() + " vs " + team2.getCountryName());
        System.out.println("-------------------");

        if (isPenaltyShootout) {
            System.out.println("Game is tied. Going to extra time.");
        }
        System.out.println(this.toString());

        //Keeps the results positive, prevents negative numbers
        int maxLength = Math.max(timeScored_Team1.size(), timeScored_Team2.size());

        for (int i = 0; i < maxLength; i++) {
            String team1Time = i < timeScored_Team1.size() ? String.valueOf(timeScored_Team1.get(i)) : " ";
            String team2Time = i < timeScored_Team2.size() ? String.valueOf(timeScored_Team2.get(i)) : " ";

            // Align the printed times
            if (team1Time.length() == 1) {
                team1Time += " ";
            }
            if (team2Time.length() == 1) {
                team2Time += " ";
            }

            int lengthDifference = Math.max(team1Time.length(), team2Time.length());

            System.out.print(team1Time + String.format("%" + (lengthDifference + 2) + "s", "|") + "   " + team2Time);
            System.out.println();
        }
            //Print out the announcement of winner for normal game and penalty game
        if (isPenaltyShootout) {
            System.out.println("Minutes Played: 90 [5]");
            System.out.println("After Penalty, Winner of this game is " + winner.getCountryName());
        } else {
            System.out.println("Minutes Played: 90");
            System.out.println("Winner of this game is " + winner.getCountryName() + " (GD: " + winner.getGoalDifference() + " GA: " + winner.getGoalsAgainst() + " GF: " + winner.getGoalsFor() + ")");
        }

        System.out.println();
        System.out.println();
    }

    /**
     * Overrides the toString method to return a string representation of the match score.
     *
     * @return a string representation of the match score
     */
    @Override
    public String toString() {
        return team1.getCountryName() + " " + scoreTeam1 + " - " + scoreTeam2 + " " + team2.getCountryName();
    }
}
