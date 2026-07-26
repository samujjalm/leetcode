package day6;

import java.util.Arrays;

import testutil.Assert;

public class WallsAndGatesTest {
    private static final int INF = Integer.MAX_VALUE;

    public static void main(String[] args) {
        basicCase();
        unreachableCellStaysInfinite();
        System.out.println("WallsAndGatesTest: all assertions passed");
    }

    static void basicCase() {
        int[][] grid = {
                {INF, -1, 0, INF},
                {INF, INF, INF, -1},
                {INF, -1, INF, -1},
                {0, -1, INF, INF}
        };
        WallsAndGates.islandsAndTreasure(grid);
        int[][] expected = {
                {3, -1, 0, 1},
                {2, 2, 1, -1},
                {1, -1, 2, -1},
                {0, -1, 3, 4}
        };
        Assert.deepEquals(expected, grid, "each cell holds its distance to the nearest gate");
    }

    static void unreachableCellStaysInfinite() {
        // The empty cell is walled off from the gate, so BFS never reaches it.
        int[][] grid = {{0, -1, INF}};
        WallsAndGates.islandsAndTreasure(grid);
        Assert.equals(INF, grid[0][2], "walled-off cell keeps its INF marker");
    }
}
