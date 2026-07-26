package day6;

import testutil.Assert;

public class RottingOrangesTest {
    public static void main(String[] args) {
        basicCase();
        noFreshOranges();
        unreachableFreshOrange();
        System.out.println("RottingOrangesTest: all assertions passed");
    }

    static void basicCase() {
        int[][] grid = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        Assert.equals(4, RottingOranges.orangesRotting(grid), "rot spreads to every orange in 4 minutes");
    }

    static void noFreshOranges() {
        // Nothing to rot, so zero minutes elapse even though a rotten orange exists.
        Assert.equals(0, RottingOranges.orangesRotting(new int[][]{{0, 2}}), "no fresh oranges means 0 minutes");
    }

    static void unreachableFreshOrange() {
        int[][] grid = {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}};
        Assert.equals(-1, RottingOranges.orangesRotting(grid), "an isolated fresh orange makes it impossible");
    }
}
