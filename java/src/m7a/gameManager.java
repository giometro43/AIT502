package m7a;

public class gameManager {

	/**
	 * GameManager class
	 * 
	 * Controls the main baseball game flow, simulating nine innings between
	 * two teams. Uses player stats to generate realistic inning results.
	 * 
	 * This will print out the 
	 * 
	 * Author: Giovanni Castillo
	 * Date: 10/13/2025
	 */	
	
	// This class runs the baseball game.
	// It simulates a game between two teams.
	// The simulateGame method plays 9 innings for both teams.
	// The printResults method shows the score and winner.
	// This helps see who wins the baseball game.

    private Team userTeam;
    private Team computerTeam;

    public void startGame() {
        // Starts the game and sets up teams
        userTeam = new Team("User Team", 1);
        computerTeam = createRandomTeam("Computer Team");
        simulateGame(userTeam, computerTeam);
        displayScoreboard(userTeam, computerTeam);
    }

    public Team createRandomTeam(String name) {
        // Creates a team with random players
        Team team = new Team(name, 2);
        for (int i = 0; i < 9; i++) {
            double avg = 0.2 + Math.random() * 0.3;
            team.addPlayer(new Player("Player" + (i+1), "Position" + (i+1), avg));
        }
        team.setStartingPitcher(new Pitcher("Pitcher1", "SP", 0.0, 3.0 + Math.random() * 2.0, 7.0 + Math.random() * 2.0));
        team.setReliefPitcher(new Pitcher("Pitcher2", "RP", 0.0, 3.0 + Math.random() * 2.0, 7.0 + Math.random() * 2.0));
        return team;
    }

    public void simulateGame(Team userTeam, Team computerTeam) {
        // Simulates a 9-inning game
        for (int inning = 0; inning < 9; inning++) {
            int userRuns = simulateInning(userTeam, computerTeam);
            int compRuns = simulateInning(computerTeam, userTeam);
            userTeam.recordScore(inning, userRuns);
            computerTeam.recordScore(inning, compRuns);
        }
    }

    public int simulateInning(Team battingTeam, Team pitchingTeam) {
        // Simulates one inning and returns runs scored
        double battingAvg = battingTeam.calculateTeamAverage();
        double pitchingERA = pitchingTeam.getStartingPitcher().getEra();
        return calculateInningScore(battingAvg, pitchingERA);
    }

    public int calculateInningScore(double battingAvg, double pitchingERA) {
        // Calculates runs based on batting average and pitching ERA
        double score = (battingAvg * 10) / (pitchingERA + 1);
        return (int)Math.round(score);
    }

    public void displayScoreboard(Team team1, Team team2) {
        // Shows inning-by-inning results and final score
        System.out.println("Scoreboard:");
        System.out.print(team1.getTeamName() + ": ");
        for (int r : team1.getInningScores()) System.out.print(r + " ");
        System.out.println("| Total: " + team1.getTotalRuns());
        System.out.print(team2.getTeamName() + ": ");
        for (int r : team2.getInningScores()) System.out.print(r + " ");
        System.out.println("| Total: " + team2.getTotalRuns());
        if (team1.getTotalRuns() > team2.getTotalRuns()) {
            System.out.println(team1.getTeamName() + " wins!");
        } else if (team2.getTotalRuns() > team1.getTotalRuns()) {
            System.out.println(team2.getTeamName() + " wins!");
        } else {
            System.out.println("It's a tie!");
        }
    }

    // This method prints the results of the game.
}