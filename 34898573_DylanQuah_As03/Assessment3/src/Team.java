/**
 * The Team class represents a football team with various attributes such as country name,
 * ranking, goals scored, goals against, goal difference, and scoring probability.
 */
public class Team {
    private String countryName;
    private int ranking;
    private int goalsFor;
    private int goalsAgainst;
    private int goalDifference;
    private int probability;
    private boolean flag;
    private final int RANKMIN = 0;

    /**
     * Constructor to initialize the team's country name and ranking.
     * The probability of scoring is derived from the ranking.
     *
     * @param countryName the name of the country the team represents
     * @param ranking     the ranking of the team
     */
    public Team(String countryName, int ranking) {
        final int fixedNumber = 20;
        this.countryName = countryName;
        this.ranking = ranking;
        this.goalsFor = 0;
        this.goalsAgainst = 0;
        this.goalDifference = 0;
        this.probability = fixedNumber - ranking;
    }

    /**
     * Getter method to return the team's ranking.
     *
     * @return the ranking of the team
     */
    public int getRanking() {
        return ranking;
    }

    /**
     * Setter method to update the team's ranking.
     * The ranking can only be updated if it is greater than the minimum allowed ranking.
     *
     * @param ranking the new ranking of the team
     * @return true if the ranking was successfully updated, false otherwise
     */
    public boolean setRanking(int ranking) {
        flag = false;
        if (ranking > RANKMIN) {
            flag = true;
            this.ranking = ranking;
        }
        return flag;
    }

    /**
     * Getter method to return the country name of the team.
     *
     * @return the country name of the team
     */
    public String getCountryName() {
        return countryName;
    }

    /**
     * Getter method to return the number of goals scored by the team.
     *
     * @return the number of goals scored by the team
     */
    public int getGoalsFor() {
        return goalsFor;
    }

    /**
     * Setter method to update the number of goals scored by the team.
     *
     * @param currentGoalsFor the new number of goals scored by the team
     */
    public void setGoalsFor(int currentGoalsFor) {
        this.goalsFor = currentGoalsFor;
    }

    /**
     * Getter method to return the number of goals conceded by the team.
     *
     * @return the number of goals conceded by the team
     */
    public int getGoalsAgainst() {
        return goalsAgainst;
    }

    /**
     * Setter method to update the number of goals conceded by the team.
     *
     * @param currentGoalsAgainst the new number of goals conceded by the team
     */
    public void setGoalsAgainst(int currentGoalsAgainst) {
        this.goalsAgainst = currentGoalsAgainst;
    }

    /**
     * Getter method to return the goal difference for the team.
     *
     * @return the goal difference for the team
     */
    public int getGoalDifference() {
        return goalDifference;
    }

    /**
     * Method to calculate and update the goal difference for the team.
     * The goal difference is the absolute difference between goals scored and goals conceded.
     */
    public void setGoalDifference() {
        if (goalsFor >= goalsAgainst) {
            this.goalDifference = goalsFor - goalsAgainst;
        } else {
            this.goalDifference = Math.abs(goalsFor - goalsAgainst);
        }
    }

    /**
     * Method to increment the number of goals scored by the team by one.
     */
    public void scoreGoal() {
        this.goalsFor++;
    }

    /**
     * Method to return the probability of the team scoring.
     * The probability is pre-calculated based on the team's ranking.
     *
     * @return the probability of the team scoring
     */
    public int setProbability() {
        return probability;
    }
}
