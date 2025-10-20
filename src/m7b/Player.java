package m7b;

public class Player {

/**
 * Player class
 * 
 * Superclass that represents a generic baseball player with shared
 * categories like name, position, and batting average.
 * 
 * Author: Giovanni Castillo
 * Date: 10/12/2025
 */

    protected String name;
    protected String position;
    protected double battingAverage;

    public Player(String name, String position, double battingAverage) {
        this.name = name;
        this.position = position;
        this.battingAverage = battingAverage;
    }

    // This class is for making a baseball player.
    // Every player has a name, a position, and a batting average.
    // The batting average shows how often the player gets a hit.
    // You can set or get the player's name, position, or average.
    // Players are used in the team lineup.

    public void displayInfo() {
        // Shows the player's info
        System.out.println("Name: " + name + ", Position: " + position + ", Batting Avg: " + battingAverage);
    }

    // This method gets the player's name.
    public String getName() {
        return name;
    }

    // This method gets the player's batting average.
    public double getBattingAverage() {
        return battingAverage;
    }

    // This method sets the player's name.
    public void setName(String name) {
        this.name = name;
    }

    // This method sets the player's position.
    public void setPosition(String position) {
        this.position = position;
    }

    // This method sets the player's batting average.
    public void setBattingAverage(double battingAverage) {
        this.battingAverage = battingAverage;
    }
}