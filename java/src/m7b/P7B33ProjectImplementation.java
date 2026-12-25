package m7b;

import java.util.Scanner;

public class P7B33ProjectImplementation {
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
    // Playoff manager used to handle the bracket and matchups
    private playoffManager pm;
    // Game manager used to generate random teams and simulate innings
    private gameManager gm;
    // User-selected team object
    private Team userTeam;

    // Method to create the user's team for the simulation
    private void createUserTeam() {
        // Create scanner for user input
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the MLB Playoff Simulation by Giovanni Castillo!");
        System.out.print("Enter your team name: ");
        String teamName = sc.nextLine();

        // Input offensive stats
        System.out.print("Enter your team’s average Batting Average (e.g., 0.275): ");
        double avgBA = sc.nextDouble();

        System.out.print("Enter your team’s average On-Base Percentage (e.g., 0.340): ");
        double avgOBP = sc.nextDouble();

        // Input pitching stats
        System.out.print("Enter your team’s average ERA (e.g., 3.75): ");
        double avgERA = sc.nextDouble();

        System.out.print("Enter your team’s average WHIP (e.g., 1.20): ");
        double avgWHIP = sc.nextDouble();

        // Create the user team and set their stats
        userTeam = new Team(teamName, 1);
        userTeam.setTeamOBP(avgOBP);
        
        // Adds 9 batters with small variation in averages
        for (int i = 0; i < 9; i++) {
            double playerBA = avgBA + (Math.random() * 0.05 - 0.025);
            userTeam.addPlayer(new Batter("Player" + (i + 1), "B" + (i + 1), playerBA, (int)(Math.random() * 30)));
        }

        // Adds pitchers using user-input ERA and WHIP
        Pitcher sp = new Pitcher("Starter", "SP", 0.0, avgERA, avgWHIP);
        Pitcher rp = new Pitcher("Reliever", "RP", 0.0, avgERA + 0.5, avgWHIP + 0.1);
        userTeam.setStartingPitcher(sp);
        userTeam.setReliefPitcher(rp);

        sc.nextLine(); // consumes newline
        System.out.println("\nYour team setup is complete: " + teamName);
        System.out.printf("Offense: BA %.3f / OBP %.3f | Pitching: ERA %.2f / WHIP %.2f%n", avgBA, avgOBP, avgERA, avgWHIP);
    } // This method lets the user input team stats to create their own team.

    // Method to initialize computer teams for the playoffs
    private void initializeComputerTeams() {
        // Create random opponents using the game manager
        gm = new gameManager();
        teams = new Team[6];
        teams[0] = userTeam; // The user team is always seed 1

        // Randomly select opponents from each division
        String[] divisions = {"AL East", "AL Central", "AL West", "NL East", "NL Central"};
        for (int i = 0; i < divisions.length; i++) {
            String teamName;
            do {
                teamName = Team.getRandomTeamFromDivision(divisions[i]);
            } while (teamName.equalsIgnoreCase(userTeam.getTeamName())); // prevents duplicate
            teams[i + 1] = gm.createRandomTeam(teamName, i + 2);
        }
    } // This method creates random computer teams for the playoffs.

    // Method to print out the playoff bracket before the games start
    private void printBracket() {
        System.out.println("\n--- PLAYOFF BRACKET ---");
        for (Team t : teams) {
            System.out.println("Seed " + t.getSeed() + ": " + t.getTeamName());
        }
    } // This method prints all playoff seeds and matchups.

    // Method to simulate the playoff rounds and determine the winner
    private void runPlayoffs() {
        // Create the playoff manager to handle rounds
        pm = new playoffManager();
        System.out.println("\n--- PLAYOFFS BEGIN ---");
        
        // Round 1 of playoffs (3 games total)
        Team wA = pm.advanceTeam(teams[0], teams[1]);
        Team wB = pm.advanceTeam(teams[2], teams[3]);
        Team wC = pm.advanceTeam(teams[4], teams[5]);

        // Semi-final round
        System.out.println("\n--- CHAMPIONSHIP SEMI ---");
        Team wAB = pm.advanceTeam(wA, wB);

        // Final championship game
        System.out.println("\n--- WORLD SERIES ---");
        Team champion = pm.advanceTeam(wAB, wC);

        // Print out final champion result
        System.out.println("\n WORLD SERIES CHAMPION: " + champion.getTeamName());
    } // This method simulates all playoff rounds until the champion is determined.

    // Main method for running the MLB playoff simulation
    public static void main(String[] args) {
        System.out.println("MLB Playoff Simulation (User-Interactive Implementation) by Giovanni Castillo on 10/12/2025");

        P7B33ProjectImplementation sim = new P7B33ProjectImplementation();
        sim.createUserTeam();         // Allows the user to enter their team stats
        sim.initializeComputerTeams(); // Creates random computer opponents
        sim.printBracket();           // Shows the full bracket with seeds
        sim.runPlayoffs();            // Starts and simulates the playoff games
    } // This method runs the entire MLB playoff simulation.
}
