package day9;

import testutil.Assert;

public class MaximumSubarrayTest {
    public static void main(String[] args) {
        basicCase();
        allNegative();
        System.out.println("MaximumSubarrayTest: all assertions passed");
    }

    static void basicCase() {
        Assert.equals(6, MaximumSubarray.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}),
                "[4,-1,2,1] sums to 6");
    }

    static void allNegative() {
        // Seeding best/current from nums[0] rather than 0 is what makes this work —
        // the subarray must be non-empty, so the answer is the least-bad element.
        Assert.equals(-1, MaximumSubarray.maxSubArray(new int[]{-3, -1, -2}), "the single least-negative element");
    }
}
