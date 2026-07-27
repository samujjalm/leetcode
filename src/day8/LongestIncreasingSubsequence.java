package day8;

import java.util.Arrays;

public class LongestIncreasingSubsequence {
    public static int lengthOfLIS(int[] nums) {
        // dp[i] = length of the longest increasing subsequence ENDING at index i.
        // Anchoring on the end index is what makes the subproblems combine: any
        // longer sequence ending at i must extend some shorter one ending earlier.
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1); // every element alone is a subsequence of length 1

        int best = 1;
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            best = Math.max(best, dp[i]);
        }
        return nums.length == 0 ? 0 : best;
    }
}
