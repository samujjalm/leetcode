package day8;

import testutil.Assert;

public class LongestIncreasingPathMatrixTest {
    public static void main(String[] args) {
        basicCase();
        singleCell();
        allEqual();
        System.out.println("LongestIncreasingPathMatrixTest: all assertions passed");
    }

    static void basicCase() {
        int[][] matrix = {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}};
        Assert.equals(4, LongestIncreasingPathMatrix.longestIncreasingPath(matrix), "1 -> 2 -> 6 -> 9");
    }

    static void singleCell() {
        Assert.equals(1, LongestIncreasingPathMatrix.longestIncreasingPath(new int[][]{{1}}), "the cell itself");
    }

    static void allEqual() {
        // Strictly increasing means equal neighbours are never traversable.
        Assert.equals(1, LongestIncreasingPathMatrix.longestIncreasingPath(new int[][]{{5, 5}, {5, 5}}),
                "equal values cannot extend a path");
    }
}
