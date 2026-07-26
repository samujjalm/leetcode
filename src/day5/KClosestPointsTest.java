package day5;

import testutil.Assert;

public class KClosestPointsTest {
    public static void main(String[] args) {
        singleClosest();
        twoClosest();
        System.out.println("KClosestPointsTest: all assertions passed");
    }

    static void singleClosest() {
        int[][] points = {{1, 3}, {-2, 2}};
        int[][] result = KClosestPoints.kClosest(points, 1);
        Assert.deepEquals(new int[][]{{-2, 2}}, result, "(-2,2) is closer to the origin than (1,3)");
    }

    static void twoClosest() {
        int[][] points = {{3, 3}, {5, -1}, {-2, 4}};
        int[][] result = KClosestPoints.kClosest(points, 2);
        // Draining a max-heap yields the farthest of the kept points first, so the
        // order here is farthest-to-closest. The problem accepts any order.
        Assert.deepEquals(new int[][]{{-2, 4}, {3, 3}}, result, "the two closest points, farthest-first");
    }
}
