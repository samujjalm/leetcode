package day9;

public class MaximumSubarray {
    public static int maxSubArray(int[] nums) {
        // Kadane's algorithm. The decision at each element is only ever:
        // extend the run so far, or start a fresh run here. A running sum that
        // has gone negative can never help what follows, so it is abandoned.
        int best = nums[0];
        int current = nums[0];

        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }
}
