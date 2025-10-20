package m7b;

/**
 * gameActions interface
 * 
 * Defines all baseball-related actions that can be performed by
 * different player types in the simulation. This replaces the old
 * Playable interface to make it easier to understand in the context
 * of baseball logic.
 * 
 * Author: Giovanni Castillo
 * Date: 10/12/2025
 */
public interface gameActions {

    // Required info display for all players that implement this interface.
    void displayInfo();

    /**
     * Simulates an at-bat between a batter and a pitcher.
     * Uses the batter's BA and the pitcher's effectiveness
     * (derived from ERA + Hits/9) to get a simple hit/out result.
     *
     * @param batter Batter at the plate
     * @param pitcher Opposing pitcher
     * @return 1 for hit (counts as a run in our simplified model), 0 for out
     */
    static int simulateAtBat(Batter batter, Pitcher pitcher) {
        // Combine BA (offense) with defensive effectiveness (lower ERA/H9 => higher effectiveness)
        double chance = batter.getBattingAverage() * pitcher.getPitchingEffectiveness();
        // Random threshold checks if this PA becomes a "hit" (1) or "out" (0)
        return Math.random() < chance ? 1 : 0;
    }

    /**
     * Simulates one inning for a batting team vs a pitcher.
     * Each batter gets one plate appearance; total "hits" become runs.
     *
     * @param battingTeam Team currently batting
     * @param pitcher Opposing pitcher for this half-inning
     * @return runs scored this inning
     */
    static int simulateInning(Team battingTeam, Pitcher pitcher) {
        int runs = 0; // tracks runs scored in this inning
        // Loop through the lineup; each Player gets one at-bat
        for (Player p : battingTeam.getLineup()) {
            // Only Batter objects take plate appearances for offense
            if (p instanceof Batter) {
                runs += simulateAtBat((Batter) p, pitcher);
            }
        }
        return runs; // inning total for this side
    }
}
