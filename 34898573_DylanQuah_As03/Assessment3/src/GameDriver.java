//Name: Dylan Matthew Quah Kwang Yung
//Student ID: 34898573

import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

/**
 * The GameDriver class runs a tournament for the Women's Football event
 * at the Woman's Football Event, starting from the quarterfinals and ending at the finals.
 */
public class GameDriver {
    private static Scanner scanner = new Scanner(System.in);

    /**
     * The main method sets up the teams,
     * sorts them by ranking, and runs the tournament.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Create the 8 teams
        Team Spain = new Team("Spain", 1);
        Team Usa = new Team("USA", 2);
        Team France = new Team("France", 3);
        Team Japan = new Team("Japan", 4);
        Team Canada = new Team("Canada", 5);
        Team Brazil = new Team("Brazil", 6);
        Team Australia = new Team("Australia", 7);
        Team Colombia = new Team("Colombia", 8);

        // Create an array to hold the teams
        Team[] teams = {Spain, Usa, France, Japan, Canada, Brazil, Australia, Colombia};

        // Sort teams by ranking
        Arrays.sort(teams, Comparator.comparingInt(Team::getRanking));

        // Print the welcome message
        printWelcomeMessage(teams);

        // Start the matches
        System.out.println("Starting from quarterfinals");
        Team[] quarterWinners = startRound(teams);
        Arrays.sort(quarterWinners, Comparator.comparingInt(Team::getRanking));

        System.out.println("Continuing to semifinals");
        Team[] semiWinners = startRound(quarterWinners);

        System.out.println("Welcome to the finals");
        Team[] finalWinners = startRound(semiWinners);

        // Print the winner and the second place team
        printWinnerAndLosers(finalWinners, semiWinners);

        // Close the scanner
        scanner.close();
    }

    /**
     * Prints the welcome message and the 8 countries with their starting rankings.
     *
     * @param teams an array of teams participating in the tournament
     */
    public static void printWelcomeMessage(Team[] teams) {
        System.out.println("------------------------------------------------------------");
        System.out.println("Welcome to the Women's Football event at the 2024 Olympics!");
        System.out.println("The participating teams are:");

        // Print the teams with their rankings
        for (Team team : teams) {
            System.out.println("(" + team.getRanking() + ") " + team.getCountryName());
        }
        System.out.println();

        // Prompts user to continue
        promptUserToContinue();
    }

    /**
     * Starts a round of matches between the countries and returns the winners of the round.
     *
     * @param teams an array of teams participating in the round
     * @return an array of teams that won their matches
     */
    public static Team[] startRound(Team[] teams) {
        Team[] winners = new Team[teams.length / 2];

        for (int i = 0; i < teams.length / 2; i++) {
            Match match = new Match(teams[i], teams[teams.length - i - 1]);
            match.playGame();
            winners[i] = match.getWinner();

            // Prompt user to continue
            promptUserToContinue();
        }

        return winners;
    }

    /**
     * Prompts the user to press enter to continue.
     */
    public static void promptUserToContinue() {
        System.out.println("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Prints the winner (gold medalist) and the runner-up (silver medalist) of the tournament.
     *
     * @param winners an array containing the winner of the final match
     * @param losers an array containing the teams that lost in the semifinals
     */
    public static void printWinnerAndLosers(Team[] winners, Team[] losers) {
        System.out.println("Congratulations to the winners of the Women's football!");
        System.out.println("=========================================================");

        Team goldMedalist = winners[0];
        System.out.println("Gold Medal: " + goldMedalist.getCountryName() + " (GD: " + goldMedalist.getGoalDifference() + ", GF: " + goldMedalist.getGoalsFor() + ", GA: " + goldMedalist.getGoalsAgainst() + ")");

        Team silverMedalist = null;
        for (Team team : losers) {
            if (!team.getCountryName().equals(goldMedalist.getCountryName())) {
                silverMedalist = team;
                break;
            }
        }

        if (silverMedalist != null) {
            System.out.println("Silver Medal: " + silverMedalist.getCountryName() + " (GD: " + silverMedalist.getGoalDifference() + ", GF: " + silverMedalist.getGoalsFor() + ", GA: " + silverMedalist.getGoalsAgainst() + ")");
        }
    }
}
