package day2;

import testutil.Assert;

public class Search2DMatrixTest {
    public static void main(String[] args) {
        targetPresent();
        targetAbsent();
        System.out.println("Search2DMatrixTest: all assertions passed");
    }

    static void targetPresent() {
        int[][] matrix = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        Assert.isTrue(Search2DMatrix.searchMatrix(matrix, 3), "3 is present");
    }

    static void targetAbsent() {
        int[][] matrix = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        Assert.isFalse(Search2DMatrix.searchMatrix(matrix, 13), "13 is not present");
    }
}
