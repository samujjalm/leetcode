package day8;

import testutil.Assert;

public class PartitionEqualSubsetSumTest {
    public static void main(String[] args) {
        splittable();
        oddTotal();
        System.out.println("PartitionEqualSubsetSumTest: all assertions passed");
    }

    static void splittable() {
        Assert.isTrue(PartitionEqualSubsetSum.canPartition(new int[]{1, 5, 11, 5}), "[11] and [1,5,5] both sum to 11");
    }

    static void oddTotal() {
        // Total is 11, so halving is impossible before any DP work is done.
        Assert.isFalse(PartitionEqualSubsetSum.canPartition(new int[]{1, 2, 3, 5}), "odd total can never split evenly");
    }
}
