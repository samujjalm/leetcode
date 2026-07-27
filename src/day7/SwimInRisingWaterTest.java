package day7;

import testutil.Assert;

public class SwimInRisingWaterTest {
    public static void main(String[] args) {
        smallGrid();
        spiralGrid();
        System.out.println("SwimInRisingWaterTest: all assertions passed");
    }

    static void smallGrid() {
        // The answer is the highest elevation on the best route, not a sum of them.
        Assert.equals(3, SwimInRisingWater.swimInWater(new int[][]{{0, 2}, {1, 3}}),
                "must wait for the water to reach elevation 3");
    }

    static void spiralGrid() {
        int[][] grid = {
                {0, 1, 2, 3, 4},
                {24, 23, 22, 21, 5},
                {12, 13, 14, 15, 16},
                {11, 17, 18, 19, 20},
                {10, 9, 8, 7, 6}
        };
        Assert.equals(16, SwimInRisingWater.swimInWater(grid), "the winding route peaks at 16");
    }
}
