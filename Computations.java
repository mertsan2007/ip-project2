public class Computations {
    /**
     * Constants
     */
    private static final double CENTS_IN_ONE_EUR = 100.0;
    private static final int MINUTES_PER_BLOCK = 45;
    private static final int BLOCK_COST_CENTS = 100;

    public static final int DEFAULT_ARRAY_SIZE = 100;
    public static final int ARRAY_GROWTH_FACTOR = 2;
    public static final int ARRAY_FIND_NOT_FOUND = -1;

    public static double convertCentsToEur(int cents) {
        return cents / CENTS_IN_ONE_EUR;
    }

    /**
     * Compute the number of blocks of a trip
     * pre: minutes >= 0
     * @param minutes
     */
    public static int tripBlocks(int minutes) {
        return (minutes + MINUTES_PER_BLOCK - 1) / MINUTES_PER_BLOCK;
    }

    /**
     * Calculate the cost of a trip in cents
     * pre: minutes >= 0
     * @param minutes
     */
    public static int tripCostCents(int minutes) {
        return tripBlocks(minutes) * BLOCK_COST_CENTS;
    }
}
