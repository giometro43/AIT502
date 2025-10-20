package m7a;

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

    // This method shows player info.
    void displayInfo();

    /**
     * Simulates an at-bat between a batter and pitcher.
     * Returns 1 for a hit or 0 for an out based on their stats.
     * 
     * @param batter The batter at the plate
     * @param pitcher The opposing pitcher
     * @return 1 for hit, 0 for out
     */
    static int simulateAtBat(Batter batter, Pitcher pitcher) {
        // Compare the batter's BA against the pitcher's effectiveness
        double chance = batter.getBattingAverage() * pitcher.getPitchingEffectiveness();
        return Math.random() < chance ? 1 : 0; // 1 for hit, 0 for out
    }

    /**
     * Simulates one inning for a batting team against a pitcher.
     * Each batter gets one at-bat and the total hits become runs.
     * 
     * @param battingTeam The team currently batting
     * @param pitcher The opposing team's pitcher
     * @return Total runs scored that inning
     */
    static int simulateInning(Team battingTeam, Pitcher pitcher) {
        int runs = 0;
        for (Player p : battingTeam.getLineup()) {
            if (p instanceof Batter) {
                runs += simulateAtBat((Batter) p, pitcher);
            }
        }
        return runs;
    }
}
