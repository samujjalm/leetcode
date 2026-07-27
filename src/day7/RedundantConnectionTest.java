package day7;

import testutil.Assert;

public class RedundantConnectionTest {
    public static void main(String[] args) {
        triangle();
        laterEdgeWins();
        System.out.println("RedundantConnectionTest: all assertions passed");
    }

    static void triangle() {
        Assert.arrayEquals(new int[]{2, 3},
                RedundantConnection.findRedundantConnection(new int[][]{{1, 2}, {1, 3}, {2, 3}}),
                "the edge that closes the 1-2-3 triangle");
    }

    static void laterEdgeWins() {
        // Several edges could be removed to break the cycle; the answer must be the
        // LAST one in input order, which is what processing edges in order gives.
        Assert.arrayEquals(new int[]{1, 4},
                RedundantConnection.findRedundantConnection(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}),
                "[1,4] closes the cycle and appears last among the cycle's edges");
    }
}
