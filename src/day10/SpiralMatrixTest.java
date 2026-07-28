package day10;

import java.util.Arrays;

import testutil.Assert;

public class SpiralMatrixTest {
    public static void main(String[] args) {
        square();
        wider();
        singleRow();
        singleColumn();
        System.out.println("SpiralMatrixTest: all assertions passed");
    }

    static void square() {
        Assert.equals(Arrays.asList(1, 2, 3, 6, 9, 8, 7, 4, 5),
                SpiralMatrix.spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}), "3x3 spiral");
    }

    static void wider() {
        Assert.equals(Arrays.asList(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7),
                SpiralMatrix.spiralOrder(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}), "3x4 spiral");
    }

    static void singleRow() {
        // Without the `top <= bottom` guard the row would be emitted twice.
        Assert.equals(Arrays.asList(1, 2, 3), SpiralMatrix.spiralOrder(new int[][]{{1, 2, 3}}), "one row");
    }

    static void singleColumn() {
        // Without the `left <= right` guard the column would be emitted twice.
        Assert.equals(Arrays.asList(1, 2, 3), SpiralMatrix.spiralOrder(new int[][]{{1}, {2}, {3}}), "one column");
    }
}
