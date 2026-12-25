package m7a;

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
    private String teamName;
    private int seed;
    private ArrayList<Player> lineup = new ArrayList<>(); // 9 batters
    private Pitcher startingPitcher;
    private Pitcher reliefPitcher;
    private int[] inningScores = new int[9];
    private int totalRuns = 0;

    public Team(String teamName, int seed) {
        this.teamName = teamName;
        this.seed = seed;
    }

    public void setLineup(ArrayList<Player> lineup) {
        this.lineup = lineup;
    } // This method sets the lineup for the team.

    public Player[] getLineup() {
        return lineup.toArray(new Player[0]);
    } // This method gets the lineup for the team.

    public void setStartingPitcher(Pitcher pitcher) {
        this.startingPitcher = pitcher;
    } // This method sets the starting pitcher.

    public Pitcher getStartingPitcher() {
        return startingPitcher;
    } // This method gets the starting pitcher.

    public void setReliefPitcher(Pitcher pitcher) {
        this.reliefPitcher = pitcher;
    } // This method sets the relief pitcher.

    public Pitcher getReliefPitcher() {
        return reliefPitcher;
    } // This method gets the relief pitcher.

    public String getTeamName() {
        return teamName;
    } // This method gets the team's name.

    public int getSeed() {
        return seed;
    } // This method gets the team's seed number.
    
    // Static array of all 30 MLB teams and their divisions
    public static final String[][] MLB_TEAMS = {
        {"Yankees", "AL East"}, {"Red Sox", "AL East"}, {"Blue Jays", "AL East"}, {"Rays", "AL East"}, {"Orioles", "AL East"},
        {"Twins", "AL Central"}, {"Guardians", "AL Central"}, {"White Sox", "AL Central"}, {"Royals", "AL Central"}, {"Tigers", "AL Central"},
        {"Astros", "AL West"}, {"Mariners", "AL West"}, {"Rangers", "AL West"}, {"Angels", "AL West"}, {"Athletics", "AL West"},
        {"Braves", "NL East"}, {"Marlins", "NL East"}, {"Mets", "NL East"}, {"Phillies", "NL East"}, {"Nationals", "NL East"},
        {"Brewers", "NL Central"}, {"Cardinals", "NL Central"}, {"Cubs", "NL Central"}, {"Pirates", "NL Central"}, {"Reds", "NL Central"},
        {"Dodgers", "NL West"}, {"Giants", "NL West"}, {"Padres", "NL West"}, {"Diamondbacks", "NL West"}, {"Rockies", "NL West"}
    };  // my team is the Dodgers since Im from LA county haha

    // Static method to get all teams in a division
    public static String[] getTeamsByDivision(String division) {
        java.util.List<String> teams = new java.util.ArrayList<>();
        for (String[] team : MLB_TEAMS) {
            if (team[1].equals(division)) {
                teams.add(team[0]);
            }
        }
        return teams.toArray(new String[0]);
    } // This method gives you all the teams in a division

    // Static method to randomly select a team from a division
    public static String getRandomTeamFromDivision(String division) {
        String[] teams = getTeamsByDivision(division);
        int idx = (int)(Math.random() * teams.length);
        return teams[idx];
    } // This method picks a random team from a division

    // This class is for making a baseball team.
    // Each team has a name and a seed number.
    // The lineup is made of 9 players.
    // There is a starting pitcher and a relief pitcher.
    // Teams are used in the playoff games.

    public void addPlayer(Player p) {
        // Adds a player to the lineup
        lineup.add(p);
    }

    public void removePlayer(String name) {
        // Removes a player from the lineup by name
        lineup.removeIf(player -> player.getName().equals(name));
    }

    public void recordScore(int inning, int runs) {
        // Records the runs for a given inning
        if (inning >= 0 && inning < inningScores.length) {
            inningScores[inning] = runs;
            totalRuns += runs;
        }
    }

    public void displayLineup() {
        // Shows all players in the lineup
        System.out.println("Lineup for " + teamName + ":");
        for (Player p : lineup) {
            p.displayInfo();
        }
    }

    public double calculateTeamAverage() {
        // Calculates the team's average batting average
        double sum = 0;
        int count = 0;
        for (Player p : lineup) {
            sum += p.getBattingAverage();
            count++;
        }
        return count > 0 ? sum / count : 0;
    }

    public int[] getInningScores() {
        return inningScores;
    }

    public int getTotalRuns() {
        return totalRuns;
    }
}