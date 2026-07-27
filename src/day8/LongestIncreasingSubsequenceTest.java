package day8;

import testutil.Assert;

public class LongestIncreasingSubsequenceTest {
    public static void main(String[] args) {
        basicCase();
        allEqual();
        System.out.println("LongestIncreasingSubsequenceTest: all assertions passed");
    }

    static void basicCase() {
        Assert.equals(4, LongestIncreasingSubsequence.lengthOfLIS(
                new int[]{10, 9, 2, 5, 3, 7, 101, 18}), "[2,3,7,101] has length 4");
    }

    static void allEqual() {
        // Strictly increasing, so equal values cannot extend each other.
        Assert.equals(1, LongestIncreasingSubsequence.lengthOfLIS(new int[]{7, 7, 7}), "equal values don't increase");
    }
}
