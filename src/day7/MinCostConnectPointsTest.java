package day7;

import testutil.Assert;

public class MinCostConnectPointsTest {
    public static void main(String[] args) {
        basicCase();
        singlePoint();
        System.out.println("MinCostConnectPointsTest: all assertions passed");
    }

    static void basicCase() {
        int[][] points = {{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}};
        Assert.equals(20, MinCostConnectPoints.minCostConnectPoints(points), "minimum spanning tree cost");
    }

    static void singlePoint() {
        // Nothing to connect, so no edges are needed at all.
        Assert.equals(0, MinCostConnectPoints.minCostConnectPoints(new int[][]{{0, 0}}), "one point costs nothing");
    }
}
