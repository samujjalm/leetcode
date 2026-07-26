package day1;

import testutil.Assert;

public class TwoSumTest {
    public static void main(String[] args) {
        basicCase();
        noSolutionReturnsNull();
        System.out.println("TwoSumTest: all assertions passed");
    }

    static void basicCase() {
        int[] result = TwoSum.twoSum(new int[]{2, 7, 11, 15}, 9);
        Assert.arrayEquals(new int[]{1, 0}, result, "basic case");
    }

    static void noSolutionReturnsNull() {
        int[] result = TwoSum.twoSum(new int[]{1, 2, 3}, 100);
        Assert.isTrue(result == null, "no solution should return null");
    }
}
