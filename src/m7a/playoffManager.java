package m7a;

/**
 * playoffManager class
 * 
 * Handles the full MLB playoff bracket sim
 * After the user chooses their team, the team is given a random seed.
 * Seeds represent rank based on season performance (random here).
 * 
 * The computer teams are generated as opponents. Each playoff round
 * sims a single game using the gameManager class and the
 * gameActions methods for inning results.
 * 
 * Author: Giovanni Castillo
 * Date: 10/12/2025
 */
public class playoffManager {

    /**
     * Sets up the playoff bracket.
     * Teams should already have seeds assigned when this is called.
     * 
     * @param teams An array of Team objects for the playoffs
     */
    public void setupBracket(Team[] teams) {
        System.out.println("Setting up playoff bracket...");
    }

    /**
     * Sims a playoff matchup between two teams and returns the winner.
     * Each game runs for nine innings, and the team with more runs advances.
     * 
     * @param team The first team
     * @param opponent The second team (opponent)
     * @return The winning Team object
     */
    public Team advanceTeam(Team team, Team opponent) {
        gameManager gm = new gameManager();
        int teamScore = 0;
        int opponentScore = 0;

        // Loop through 9 innings for both teams
        for (int inning = 1; inning <= 9; inning++) {
            teamScore += gameActions.simulateInning(team, opponent.getStartingPitcher());
            opponentScore += gameActions.simulateInning(opponent, team.getStartingPitcher());
        }

        // Print inning results for both teams
        System.out.println(team.getTeamName() + " scored " + teamScore + " runs.");
        System.out.println(opponent.getTeamName() + " scored " + opponentScore + " runs.");

        // Determine and return winner
        Team winner = teamScore > opponentScore ? team : opponent;
        System.out.println("Winner: " + winner.getTeamName());
        return winner;
    }

    /**
     * Prints all teams and their seeds in the current bracket.
     * 
     * @param teams An array of teams in the playoffs
     */
    public void printBracket(Team[] teams) {
        System.out.println("Playoff Bracket:");
        for (Team t : teams) {
            System.out.println("Seed " + t.getSeed() + ": " + t.getTeamName());
        }
    }
}
