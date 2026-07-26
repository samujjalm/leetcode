package day2;

import testutil.Assert;

public class LargestRectangleInHistogramTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("LargestRectangleInHistogramTest: all assertions passed");
    }

    static void basicCase() {
        int[] heights = {2, 1, 5, 6, 2, 3};
        Assert.equals(10, LargestRectangleInHistogram.largestRectangleArea(heights), "bars of height 5,6 form the widest tall rectangle");
    }
}
