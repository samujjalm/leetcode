package day8;

import testutil.Assert;

public class MaxProductSubarrayTest {
    public static void main(String[] args) {
        basicCase();
        zeroResetsTheRun();
        twoNegativesMakeAPositive();
        System.out.println("MaxProductSubarrayTest: all assertions passed");
    }

    static void basicCase() {
        Assert.equals(6, MaxProductSubarray.maxProduct(new int[]{2, 3, -2, 4}), "2*3 = 6 beats any run crossing -2");
    }

    static void zeroResetsTheRun() {
        Assert.equals(0, MaxProductSubarray.maxProduct(new int[]{-2, 0, -1}), "0 is the best available product");
    }

    static void twoNegativesMakeAPositive() {
        // This is exactly why the running MINIMUM must be tracked: -2*3 = -6 is the
        // min, and multiplying by -4 turns it into the winning 24.
        Assert.equals(24, MaxProductSubarray.maxProduct(new int[]{-2, 3, -4}), "the whole array multiplies to 24");
    }
}
