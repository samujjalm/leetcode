package day8;

import java.util.Arrays;

public class CoinChange {
    public static int coinChange(int[] coins, int amount) {
        // dp[a] = fewest coins summing to exactly a.
        // amount + 1 is a safe "impossible" sentinel: no real answer can exceed
        // `amount` coins (every coin is worth at least 1), so it never wins a min().
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0; // zero coins make zero

        // Build every amount from the bottom up, so dp[a - coin] is already final.
        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a) {
                    dp[a] = Math.min(dp[a], dp[a - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
}
