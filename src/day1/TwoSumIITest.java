package day1;

import testutil.Assert;

public class TwoSumIITest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("TwoSumIITest: all assertions passed");
    }

    static void basicCase() {
        int[] result = TwoSumII.twoSum(new int[]{2, 7, 11, 15}, 9);
        Assert.arrayEquals(new int[]{1, 2}, result, "1-indexed positions of the pair summing to target");
    }
}
