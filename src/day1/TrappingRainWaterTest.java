package day1;

import testutil.Assert;

public class TrappingRainWaterTest {
    public static void main(String[] args) {
        basicCase();
        flatTerrainTrapsNothing();
        System.out.println("TrappingRainWaterTest: all assertions passed");
    }

    static void basicCase() {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        Assert.equals(6, TrappingRainWater.trap(height), "classic example traps 6 units");
    }

    static void flatTerrainTrapsNothing() {
        Assert.equals(0, TrappingRainWater.trap(new int[]{3, 3, 3}), "flat terrain traps nothing");
    }
}
