package day2;

import testutil.Assert;

public class SlidingWindowMaximumTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("SlidingWindowMaximumTest: all assertions passed");
    }

    static void basicCase() {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int[] expected = {3, 3, 5, 5, 6, 7};
        Assert.arrayEquals(expected, SlidingWindowMaximum.maxSlidingWindow(nums, 3), "max of each size-3 window");
    }
}
