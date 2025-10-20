package m7a;

public class P7A33ProjectDesign {
	/**
	 * MLB Playoff Simulation Design Class by Giovanni Castillo on 10/12/2025
	 *
	 * Requirements:
	 * Create an initial design of classes and APIs to implement the simulation.
	 * All programs must be included in the package m7a.
	 * Start program output with a printed line containing the program name, author, and date.
	 * Add your name as the author of the program in each file.
	 * Include both JavaDoc and inline comments. At least one explanatory inline comment for every 3-5 lines of code, 
	 * written in your own words to demonstrate understanding of program flow.
	 * Programs with incomplete or missing comments will receive zero or partial grade.
	 * Submit a PDF file containing execution screenshots in the IDE showing both code and complete execution view.
	 * Each screenshot must show the program name, author, and date. If input is provided via command line, 
	 * include a screenshot of the command line settings before execution.
	 **/
	
	
    // Array to hold Team objects participating in the playoffs
    private Team[] teams;
    // 2D array to represent the playoff bracket (rounds and matchups)
    private String[][] bracket;
    // Variable to store the winner of the simulation
    private String champion;

    // Method to initialize the teams for the simulation
    private void initializeTeams() {
        // Randomly select one team from each division
        String[] divisions = {"AL East", "AL Central", "AL West", "NL East", "NL Central", "NL West"};
        teams = new Team[divisions.length];
        for (int i = 0; i < divisions.length; i++) {
            String teamName = Team.getRandomTeamFromDivision(divisions[i]);
            teams[i] = new Team(teamName, i + 1); // Assign seed based on order
        }
    } // This method picks random teams for the playoffs.

    // Method to set up the playoff bracket
    private void setupBracket() {
        // Set up bracket with randomly selected teams from each division
        bracket = new String[1][teams.length / 2]; // 1 round, 3 matchups
        for (int i = 0; i < teams.length; i += 2) {
            bracket[0][i / 2] = teams[i].getTeamName() + " vs " + teams[i + 1].getTeamName();
        }
    } // This method sets up the playoff matchups.

    // Method to simulate the playoff games
    private void simulateGames() {
        // Placeholder: Simulate games and determine a champion
        champion = null; // No champion determined yet
    } // This method would run the playoff games, but it's not done yet.

    // Method to display the results of the simulation
    private void displayResults() {
        System.out.println("Playoff Matchups:");
        for (int i = 0; i < bracket[0].length; i++) {
            System.out.println(bracket[0][i]);
        }
        if (champion == null) {
            System.out.println("Simulation logic not implemented yet. No champion determined.");
        } else {
            System.out.println("Champion: " + champion);
        }
    } // This method shows the playoff matchups and the champion (if there is one).

    public static void main(String[] args) {
        System.out.println("MLB Playoff Simulation by Giovanni Castillo on 10/12/2025");
        P7A33ProjectDesign sim = new P7A33ProjectDesign();
        sim.initializeTeams();
        sim.setupBracket();
        sim.simulateGames();
        sim.displayResults();
    }

}