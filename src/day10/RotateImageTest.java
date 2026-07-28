package day10;

import testutil.Assert;

public class RotateImageTest {
    public static void main(String[] args) {
        threeByThree();
        twoByTwo();
        singleCell();
        System.out.println("RotateImageTest: all assertions passed");
    }

    static void threeByThree() {
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        RotateImage.rotate(m);
        Assert.deepEquals(new int[][]{{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}, m, "90 degrees clockwise");
    }

    static void twoByTwo() {
        int[][] m = {{1, 2}, {3, 4}};
        RotateImage.rotate(m);
        Assert.deepEquals(new int[][]{{3, 1}, {4, 2}}, m, "smallest non-trivial rotation");
    }

    static void singleCell() {
        int[][] m = {{5}};
        RotateImage.rotate(m);
        Assert.deepEquals(new int[][]{{5}}, m, "1x1 is unchanged");
    }
}
