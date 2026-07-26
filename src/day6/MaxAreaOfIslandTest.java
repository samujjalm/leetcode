package day6;

import testutil.Assert;

public class MaxAreaOfIslandTest {
    public static void main(String[] args) {
        basicCase();
        noLand();
        System.out.println("MaxAreaOfIslandTest: all assertions passed");
    }

    static void basicCase() {
        int[][] grid = {
                {0, 0, 1, 0},
                {1, 1, 0, 0},
                {0, 1, 1, 0},
                {0, 0, 0, 1}
        };
        Assert.equals(4, MaxAreaOfIsland.maxAreaOfIsland(grid), "largest connected island has 4 cells");
    }

    static void noLand() {
        Assert.equals(0, MaxAreaOfIsland.maxAreaOfIsland(new int[][]{{0, 0}, {0, 0}}), "all water yields 0");
    }
}
