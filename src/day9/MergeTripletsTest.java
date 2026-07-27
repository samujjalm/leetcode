package day9;

import testutil.Assert;

public class MergeTripletsTest {
    public static void main(String[] args) {
        reachable();
        poisonedByExcess();
        System.out.println("MergeTripletsTest: all assertions passed");
    }

    static void reachable() {
        int[][] triplets = {{2, 5, 3}, {1, 8, 4}, {1, 7, 5}};
        Assert.isTrue(MergeTriplets.mergeTriplets(triplets, new int[]{2, 7, 5}), "usable triplets supply every position");
    }

    static void poisonedByExcess() {
        // Every triplet has some value above the target, and merging only takes
        // maximums, so an overshoot can never be undone.
        int[][] triplets = {{3, 4, 5}, {4, 5, 6}};
        Assert.isFalse(MergeTriplets.mergeTriplets(triplets, new int[]{3, 2, 5}), "all triplets overshoot somewhere");
    }
}
