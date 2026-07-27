package day8;

import testutil.Assert;

public class UniquePathsTest {
    public static void main(String[] args) {
        basicCases();
        singleCell();
        System.out.println("UniquePathsTest: all assertions passed");
    }

    static void basicCases() {
        Assert.equals(28, UniquePaths.uniquePaths(3, 7), "3x7 grid");
        Assert.equals(3, UniquePaths.uniquePaths(3, 2), "3x2 grid");
    }

    static void singleCell() {
        // Already at the destination — the empty path counts as one.
        Assert.equals(1, UniquePaths.uniquePaths(1, 1), "start is the finish");
    }
}
