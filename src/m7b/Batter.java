package m7b;
/**
 * Batter class
 * 
 * Subclass of Player that adds batting stats like
 * home runs and includes a swingBat() action that creats the games score
 * 
 * Keep in mind: some things have to be removed from the simulation like defense of players that are fielders.
 * It would be hard because we would have to create a whole new set of stats to 
 * simulate the field and the side of the field the ball is hit at etc.
 * 
 * So we only focus on the batter average (BA),so that means how
 * often the batter gets a hit. That is compared to the pitcher ERA (earned run average)
 * which is how many runs the pitcher gives up on average.
 * 
 * Author: Giovanni Castillo
 * Date: 10/12/2025
 */

// This class is for a batter in baseball.
// A batter is a type of player who tries to hit the ball.
// The batter uses their batting average to see if they get a hit.
// The swingBat method checks if the batter gets a hit or not.
// Batters are part of the team lineup.
public class Batter extends Player implements gameActions {

    private int homeRuns; // simple extra stat for batters

    /**
     * Constructs a Batter.
     * @param name player name
     * @param position player position
     * @param battingAverage batting average used in the sim
     * @param homeRuns home runs for display
     */
    public Batter(String name, String position, double battingAverage, int homeRuns) {
        super(name, position, battingAverage);
        this.homeRuns = homeRuns;
    }

    /**
     * Attempts a swing. Returns 1 run on a "hit" (very simplified),
     * otherwise 0. We base this only on battingAverage per the design.
     * @return 1 for hit, 0 for out
     */
    public int swingBat() {
        // Simulate a swing: BA ~ chance to succeed; 1 = run, 0 = out
        return Math.random() < this.battingAverage ? 1 : 0;
    }

    /** Shows batter info (name, position, AVG, HR). */

    public void displayInfo() {
        System.out.println(
            "Name: " + name + ", Position: " + position +
            ", Batting Avg: " + battingAverage + ", Home Runs: " + homeRuns
        );
    }

    /** @return home run count (for display only) */
    public int getHomeRuns() {
        return homeRuns;
    }

    /** Sets home run count (not used in sim math, for display only). */
    public void setHomeRuns(int homeRuns) {
        this.homeRuns = homeRuns;
    }
}
