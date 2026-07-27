package day8;

public class MaxProductSubarray {
    public static int maxProduct(int[] nums) {
        int best = nums[0];
        // A very negative running product is valuable: one more negative flips it
        // to a large positive. So the minimum must be tracked alongside the maximum.
        int curMax = nums[0];
        int curMin = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int n = nums[i];
            // Snapshot before overwriting — curMin below must use the OLD curMax.
            int prevMax = curMax;
            // Starting fresh at n is also an option, which is what handles a zero
            // resetting the run.
            curMax = Math.max(n, Math.max(prevMax * n, curMin * n));
            curMin = Math.min(n, Math.min(prevMax * n, curMin * n));
            best = Math.max(best, curMax);
        }
        return best;
    }
}
