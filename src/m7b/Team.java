package m7b;

import java.util.ArrayList;

public class Team {
	/**
	 * Team class
	 * 
	 * Represents a baseball team containing a lineup of players.
	 * The user will create a 9 player team for the batting lineup then 1 starting pitcher and 1 relief pitcher.
	 * This is an MLB sim so the user picks the team they want to play as.
	 * Then after giving their players names and stats, they will be brought over to the gameManager and gameActions classes
	 * 
	 * There is the user team and the computer team that are created and their stats face off against each other.
	 * 
	 * Author: Giovanni Castillo
	 * Date: 10/13/2025
	 */

    private String teamName; // name of the team
    private int seed; // number used to rank the team in playoffs
    private ArrayList<Player> lineup = new ArrayList<>(); // list of 9 batters
    private Pitcher startingPitcher; // team’s main pitcher
    private Pitcher reliefPitcher; // backup pitcher for later innings
    private int[] inningScores = new int[9]; // runs scored each inning
    private int totalRuns = 0; // total runs scored by the team

    private double teamOBP = 0.330; // team’s on-base percentage, default value

    public Team(String teamName, int seed) {
        this.teamName = teamName; // sets the team name
        this.seed = seed; // sets the team seed
    }

    // sets the batting lineup
    public void setLineup(ArrayList<Player> lineup) { this.lineup = lineup; }

    // returns all players in the lineup
    public Player[] getLineup() { return lineup.toArray(new Player[0]); }

    // sets the starting pitcher
    public void setStartingPitcher(Pitcher pitcher) { this.startingPitcher = pitcher; }

    // gets the starting pitcher
    public Pitcher getStartingPitcher() { return startingPitcher; }

    // sets the relief pitcher
    public void setReliefPitcher(Pitcher pitcher) { this.reliefPitcher = pitcher; }

    // gets the relief pitcher
    public Pitcher getReliefPitcher() { return reliefPitcher; }

    // gets the team name
    public String getTeamName() { return teamName; }

    // gets the seed number
    public int getSeed() { return seed; }

    // sets the team’s OBP value
    public void setTeamOBP(double obp) { this.teamOBP = obp; }

    // gets the team’s OBP value
    public double getTeamOBP() { return teamOBP; }

    // list of all MLB teams grouped by divisions
    public static final String[][] MLB_TEAMS = {
        {"Yankees", "AL East"}, {"Red Sox", "AL East"}, {"Blue Jays", "AL East"}, {"Rays", "AL East"}, {"Orioles", "AL East"},
        {"Twins", "AL Central"}, {"Guardians", "AL Central"}, {"White Sox", "AL Central"}, {"Royals", "AL Central"}, {"Tigers", "AL Central"},
        {"Astros", "AL West"}, {"Mariners", "AL West"}, {"Rangers", "AL West"}, {"Angels", "AL West"}, {"Athletics", "AL West"},
        {"Braves", "NL East"}, {"Marlins", "NL East"}, {"Mets", "NL East"}, {"Phillies", "NL East"}, {"Nationals", "NL East"},
        {"Brewers", "NL Central"}, {"Cardinals", "NL Central"}, {"Cubs", "NL Central"}, {"Pirates", "NL Central"}, {"Reds", "NL Central"},
        {"Dodgers", "NL West"}, {"Giants", "NL West"}, {"Padres", "NL West"}, {"Diamondbacks", "NL West"}, {"Rockies", "NL West"}
    };

    // gets all teams from one MLB division
    public static String[] getTeamsByDivision(String division) {
        java.util.List<String> teams = new java.util.ArrayList<>(); // creates a list for team names
        for (String[] team : MLB_TEAMS) { // goes through every MLB team
            if (team[1].equals(division)) teams.add(team[0]); // adds team if division matches
        }
        return teams.toArray(new String[0]); // returns the teams as an array
    }

    // randomly picks a team from the given division
    public static String getRandomTeamFromDivision(String division) {
        String[] teams = getTeamsByDivision(division); // gets teams from that division
        int idx = (int)(Math.random() * teams.length); // random index number
        return teams[idx]; // returns the random team name
    }

    // adds a player to the lineup
    public void addPlayer(Player p) { lineup.add(p); }

    // removes a player from the lineup by name
    public void removePlayer(String name) { lineup.removeIf(player -> player.getName().equals(name)); }

    // records runs scored in an inning
    public void recordScore(int inning, int runs) {
        if (inning >= 0 && inning < inningScores.length) { // checks inning number is valid
            inningScores[inning] = runs; // saves runs for that inning
            totalRuns += runs; // adds to total runs
        }
    }

    // shows all players in the lineup
    public void displayLineup() {
        System.out.println("Lineup for " + teamName + ":"); // prints team name
        for (Player p : lineup) p.displayInfo(); // prints info for each player
    }

    // calculates the team’s average batting average
    public double calculateTeamAverage() {
        double sum = 0; int count = 0; // keeps track of total average and number of players
        for (Player p : lineup) { sum += p.getBattingAverage(); count++; } // adds all player averages
        return count > 0 ? sum / count : 0; // returns the team average
    }

    // returns the inning-by-inning scores
    public int[] getInningScores() { return inningScores; }

    // returns the total runs for the game
    public int getTotalRuns() { return totalRuns; }
}
