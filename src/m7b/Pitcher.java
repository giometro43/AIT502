package m7b;

public class Pitcher extends Player implements gameActions {
	/**
	 * Pitcher class
	 * 
	 * Extends Player to represent a pitching player. Adds ERA (Earned Run Average)
	 * and hits-per-nine statistics and a method to calculate pitching effectiveness.
	 * 
	 * Defense is sort of hard to calculate since there is also fielding players like the outfield etc.
	 * So to simplfy it we just have the defense to be calculated by the pitcher's ERA and WHIP
	 * 
	 * So the higher the ERA the more likely the batter is to get a hit. 
	 * WHIP is walks plus hits per inning pitched, meaning the lower the WHIP the better the pitcher is.
	 * 
	 * 
	 * Author: Giovanni Castillo
	 * Date: 10/12/2025
	 */

    // This class is for a pitcher in baseball.
    // A pitcher throws the ball to the batter.
    // Pitchers have stats like ERA and hits per nine.
    // ERA means how many runs the pitcher gives up.
    // Hits per nine means how many hits the pitcher gives up every nine innings.

    private double era;
    private double hitsPerNine;

    public Pitcher(String name, String position, double battingAverage, double era, double hitsPerNine) {
        super(name, position, battingAverage);
        this.era = era;
        this.hitsPerNine = hitsPerNine;
    }

    public void pitchBall() {
        // Simulates pitching the ball
        System.out.println(name + " pitches the ball.");
    }

    public double getPitchingEffectiveness() {
        // Calculates pitching effectiveness
        return 1.0 / (era + hitsPerNine);
    }

    public void displayInfo() {
        // Shows the pitcher's info
        System.out.println("Name: " + name + ", Position: " + position + ", ERA: " + era + ", Hits/9: " + hitsPerNine);
    }

    public double getEra() {
        return era;
    }

    public void setEra(double era) {
        this.era = era;
    }

    public double getHitsPerNine() {
        return hitsPerNine;
    }

    public void setHitsPerNine(double hitsPerNine) {
        this.hitsPerNine = hitsPerNine;
    }
}