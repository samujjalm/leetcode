package day1;

import testutil.Assert;

public class MostWaterTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("MostWaterTest: all assertions passed");
    }

    static void basicCase() {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        Assert.equals(49, new MostWater().maxArea(height), "max area between two walls");
    }
}
