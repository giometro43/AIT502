package m7b;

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
        computerTeam = createRandomTeam("Computer Team", 2); // fixed: added seed argument
        simulateGame(userTeam, computerTeam);
        displayScoreboard(userTeam, computerTeam);
    }

    public Team createRandomTeam(String name, int seed) {
        // Creates a team with random players
        Team team = new Team(name, seed);
        for (int i = 0; i < 9; i++) {
            double avg = 0.240 + Math.random() * 0.020; // 0.240–0.260 tighter realistic range
            team.addPlayer(new Player("Player" + (i+1), "Position" + (i+1), avg));
        }

        // Generate near-average MLB pitching (around league norms)
        double era = 3.50 + (Math.random() - 0.5) * 0.8;   // 3.1–3.9
        double whip = 1.25 + (Math.random() - 0.5) * 0.2;  // 1.15–1.35
        Pitcher sp = new Pitcher("Pitcher1", "SP", 0.0, era, whip);
        Pitcher rp = new Pitcher("Pitcher2", "RP", 0.0, era + 0.2, whip + 0.05);
        team.setStartingPitcher(sp);
        team.setReliefPitcher(rp);

        return team;
    }


    public void simulateGame(Team userTeam, Team computerTeam) {
        // Simulates a 9-inning game
        int inning = 0;

        // Simulate standard 9 innings
        while (inning < 9) {
            int userRuns = calculateInningScore(
                userTeam.calculateTeamAverage(), 
                0.330, 
                computerTeam.getStartingPitcher().getEra(), 
                computerTeam.getStartingPitcher().getHitsPerNine()
            );
            int compRuns = calculateInningScore(
                computerTeam.calculateTeamAverage(), 
                0.330, 
                userTeam.getStartingPitcher().getEra(), 
                userTeam.getStartingPitcher().getHitsPerNine()
            );

            userTeam.recordScore(inning, userRuns);
            computerTeam.recordScore(inning, compRuns);
            inning++;
        }

        // If tied after 9 innings, continue into extras until winner found
        while (userTeam.getTotalRuns() == computerTeam.getTotalRuns()) {
            int userRuns = calculateInningScore(
                userTeam.calculateTeamAverage(), 
                0.330, 
                computerTeam.getStartingPitcher().getEra(), 
                computerTeam.getStartingPitcher().getHitsPerNine()
            );
            int compRuns = calculateInningScore(
                computerTeam.calculateTeamAverage(), 
                0.330, 
                userTeam.getStartingPitcher().getEra(), 
                userTeam.getStartingPitcher().getHitsPerNine()
            );

            // Slight random boost to avoid endless ties
            if (Math.random() > 0.5) userRuns += 1;
            if (Math.random() < 0.3) compRuns -= 1;
            if (compRuns < 0) compRuns = 0;

            userTeam.recordScore(inning, userRuns);
            computerTeam.recordScore(inning, compRuns);
            inning++;

            if (userTeam.getTotalRuns() != computerTeam.getTotalRuns()) break;
        }
    }


    public int calculateInningScore(double battingAvg, double onBasePct, double pitchingERA, double pitchingWHIP) {
        // Calculates runs based on batting average and pitching ERA and now also WHIP and OBP
        double offenseScore = (0.7 * battingAvg) + (0.3 * onBasePct);
        double defenseScore = (pitchingERA + pitchingWHIP) / 2.0;

        // Prevent division by a near-zero value that could inflate scores
        if (defenseScore < 0.1) defenseScore = 0.1;

        // Normalize to MLB ranges and weight offense more heavily
        double offenseRatio = offenseScore / 0.300;     // 1.0 = average MLB offense
        double defenseRatio = defenseScore / 3.50;      // 1.0 = average MLB defense

        // Calculate advantage: better hitting, weaker pitching = more runs
        double advantage = offenseRatio * (3.50 / defenseScore);


        // Apply balanced scaling for realistic score outcomes
        double skillFactor = Math.pow(advantage, 1.1); // reduced exponent for stability

        // Add slight random variance
        double randomness = 0.9 + (Math.random() * 0.2); // 0.9–1.1 range

        // Scale down expected runs to realistic values
        double expectedRuns = (skillFactor * 0.45) * randomness;

        // Add mild inning-to-inning variance
        expectedRuns += (Math.random() - 0.5) * 0.2;

        // Clamp range (0–3 runs per inning)
        return (int) Math.round(Math.max(0, Math.min(expectedRuns, 3)));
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
        } else {
            System.out.println(team2.getTeamName() + " wins!");
        }
    }

    // This method prints the results of the game.
}
