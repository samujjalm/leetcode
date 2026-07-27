package day7;

import testutil.Assert;

public class MinCostClimbingStairsTest {
    public static void main(String[] args) {
        shortStaircase();
        longStaircase();
        System.out.println("MinCostClimbingStairsTest: all assertions passed");
    }

    static void shortStaircase() {
        // Start at index 1 and jump two: pay 15 only.
        Assert.equals(15, MinCostClimbingStairs.minCostClimbingStairs(new int[]{10, 15, 20}),
                "starting at index 1 skips both expensive steps");
    }

    static void longStaircase() {
        Assert.equals(6, MinCostClimbingStairs.minCostClimbingStairs(
                new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1}), "cheapest route pays six 1s");
    }
}
