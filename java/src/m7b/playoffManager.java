package m7b;

/**
 * playoffManager class
 * 
 * Handles the full MLB playoff bracket sim
 * After the user chooses their team, the team is given a random seed.
 * Seeds represent rank based on season performance (random here).
 * 
 * The computer teams are generated as opponents. Each playoff round
 * sims a single game using the gameManager class and the
 * gameActions methods for inning results.
 * 
 * Author: Giovanni Castillo
 * Date: 10/12/2025
 */
public class playoffManager {

    /** Optional: print seeding. */
    public void setupBracket(Team[] teams) {
        System.out.println("Setting up playoff bracket...");
    }

    /**
     * Plays one 9-inning game and returns the winner.
     * Uses the same inning formula as gameManager.
     */
    public Team advanceTeam(Team team, Team opponent) {
        gameManager gm = new gameManager();
        int teamScore = 0;
        int opponentScore = 0;

        // nine innings
        for (int inning = 1; inning <= 9; inning++) {
            // Team offense vs opponent pitching
            int r1 = gm.calculateInningScore(
                team.calculateTeamAverage(),
                resolveOBP(team),
                opponent.getStartingPitcher().getEra(),
                opponent.getStartingPitcher().getHitsPerNine()
            );

            // Opponent offense vs team pitching
            int r2 = gm.calculateInningScore(
                opponent.calculateTeamAverage(),
                resolveOBP(opponent),
                team.getStartingPitcher().getEra(),
                team.getStartingPitcher().getHitsPerNine()
            );

            // Add team-specific randomness so results aren't mirrored
            r1 += (Math.random() < 0.3 ? 1 : 0);
            r2 += (Math.random() < 0.25 ? 1 : 0);

            teamScore += r1;
            opponentScore += r2;
        }

        // Handle extra innings if tied
        int inning = 10;
        while (teamScore == opponentScore) {
            int r1 = gm.calculateInningScore(
                team.calculateTeamAverage(),
                resolveOBP(team),
                opponent.getStartingPitcher().getEra(),
                opponent.getStartingPitcher().getHitsPerNine()
            );

            int r2 = gm.calculateInningScore(
                opponent.calculateTeamAverage(),
                resolveOBP(opponent),
                team.getStartingPitcher().getEra(),
                team.getStartingPitcher().getHitsPerNine()
            );

            // Extra innings variance
            r1 += (Math.random() < 0.4 ? 1 : 0);
            r2 += (Math.random() < 0.2 ? 1 : 0);

            teamScore += r1;
            opponentScore += r2;
            inning++;

            if (inning > 20) break; // safety break if extremely tied
        }

        System.out.println(team.getTeamName() + " scored " + teamScore + " runs.");
        System.out.println(opponent.getTeamName() + " scored " + opponentScore + " runs.");

        Team winner = (teamScore > opponentScore) ? team : opponent;
        System.out.println("Winner: " + winner.getTeamName());
        return winner;
    }

    /** If a team has OBP set, use it; else estimate it from BA for CPU teams. */
    private double resolveOBP(Team t) {
        double obp = t.getTeamOBP();
        if (obp <= 0.0) {
            // fallback estimate if not set (BA + ~.065)
            obp = Math.min(1.0, t.calculateTeamAverage() + 0.065);
        }
        return obp;
    }

    public void printBracket(Team[] teams) {
        System.out.println("Playoff Bracket:");
        for (Team t : teams) {
            System.out.println("Seed " + t.getSeed() + ": " + t.getTeamName());
        }
    }
}
