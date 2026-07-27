package day8;

public class PartitionEqualSubsetSum {
    public static boolean canPartition(int[] nums) {
        int total = 0;
        for (int n : nums) {
            total += n;
        }
        // An odd total can never split into two equal halves.
        if (total % 2 != 0) {
            return false;
        }
        int target = total / 2;

        // Reduces to subset-sum: can any subset reach exactly half the total?
        // dp[s] = is sum s reachable with the items seen so far.
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int num : nums) {
            // Iterate DOWNWARD so each item is used at most once — going upward would
            // let dp[s - num] already include `num` from this same iteration.
            for (int s = target; s >= num; s--) {
                if (dp[s - num]) {
                    dp[s] = true;
                }
            }
        }
        return dp[target];
    }
}
