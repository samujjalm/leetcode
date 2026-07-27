package day8;

import testutil.Assert;

public class TargetSumTest {
    public static void main(String[] args) {
        basicCase();
        singleNumber();
        System.out.println("TargetSumTest: all assertions passed");
    }

    static void basicCase() {
        // Five ways to place +/- signs on five 1s so they sum to 3.
        Assert.equals(5, TargetSum.findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3), "five sign assignments reach 3");
    }

    static void singleNumber() {
        Assert.equals(1, TargetSum.findTargetSumWays(new int[]{1}, 1), "only +1 works");
    }
}
