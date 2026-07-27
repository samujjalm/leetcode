package day7;

public class HouseRobber {
    public static int rob(int[] nums) {
        // At each house the choice is: skip it (keep the best through the previous
        // house), or rob it (its value plus the best through two houses back).
        // Only those two running totals are ever needed.
        int twoBack = 0; // best loot excluding the previous house
        int oneBack = 0; // best loot including everything up to the previous house
        for (int value : nums) {
            int current = Math.max(oneBack, twoBack + value);
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }
}
