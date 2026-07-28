package day10;

import testutil.Assert;

public class SetMatrixZeroesTest {
    public static void main(String[] args) {
        centreZero();
        zeroInFirstRowAndColumn();
        System.out.println("SetMatrixZeroesTest: all assertions passed");
    }

    static void centreZero() {
        int[][] m = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        SetMatrixZeroes.setZeroes(m);
        Assert.deepEquals(new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}, m, "the middle zero clears its row and column");
    }

    static void zeroInFirstRowAndColumn() {
        // The marker rows are themselves zeroed here, which is exactly why the first
        // row/column are written LAST and the first column needs a separate flag.
        int[][] m = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
        SetMatrixZeroes.setZeroes(m);
        Assert.deepEquals(new int[][]{{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}}, m, "zeros in the marker lanes");
    }
}
