package m7a;

public class Batter extends Player implements gameActions {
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

    private int homeRuns;

    public Batter(String name, String position, double battingAverage, int homeRuns) {
        super(name, position, battingAverage);
        this.homeRuns = homeRuns;
    }

    // This method lets the batter try to hit the ball.
    public int swingBat() {
        // Simulate a swing, return 1 for hit, 0 for out, based only on BA
        return Math.random() < this.battingAverage ? 1 : 0;
    }

    public void displayInfo() {
        // Shows the batter's info
        System.out.println("Name: " + name + ", Position: " + position + ", Batting Avg: " + battingAverage + ", Home Runs: " + homeRuns);
    }

    public int getHomeRuns() {
        return homeRuns;
    }

    public void setHomeRuns(int homeRuns) {
        this.homeRuns = homeRuns;
    }
}