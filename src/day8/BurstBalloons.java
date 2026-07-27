package day8;

public class BurstBalloons {
    public static int maxCoins(int[] nums) {
        int n = nums.length;
        // Pad with 1s so every real balloon has a neighbour, removing all edge cases.
        int[] balloons = new int[n + 2];
        balloons[0] = 1;
        balloons[n + 1] = 1;
        System.arraycopy(nums, 0, balloons, 1, n);

        // dp[left][right] = best coins from bursting everything strictly between
        // left and right, with both of those left intact.
        int[][] dp = new int[n + 2][n + 2];

        // The insight: don't ask which balloon to burst FIRST — its neighbours keep
        // changing. Ask which is burst LAST in a range. That one's neighbours are then
        // fixed at the range's borders, which splits the range into two independent
        // subproblems.
        for (int length = 1; length <= n; length++) {          // window size
            for (int left = 0; left + length + 1 <= n + 1; left++) {
                int right = left + length + 1;
                for (int last = left + 1; last < right; last++) {
                    int coins = balloons[left] * balloons[last] * balloons[right]
                              + dp[left][last] + dp[last][right];
                    dp[left][right] = Math.max(dp[left][right], coins);
                }
            }
        }
        return dp[0][n + 1];
    }
}
