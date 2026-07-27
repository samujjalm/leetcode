package day8;

public class CoinChangeII {
    public static int change(int amount, int[] coins) {
        // dp[a] = number of COMBINATIONS summing to a.
        int[] dp = new int[amount + 1];
        dp[0] = 1; // exactly one way to make 0: pick nothing

        // The coin loop must be OUTSIDE. Fixing a coin before sweeping amounts means
        // combinations are only ever built in non-decreasing coin order, so {1,2} and
        // {2,1} are counted once. Swapping the loops counts permutations instead.
        for (int coin : coins) {
            for (int a = coin; a <= amount; a++) {
                // Going upward is deliberate here: a coin may be reused any number
                // of times, unlike the 0/1 knapsack in Partition Equal Subset Sum.
                dp[a] += dp[a - coin];
            }
        }
        return dp[amount];
    }
}
