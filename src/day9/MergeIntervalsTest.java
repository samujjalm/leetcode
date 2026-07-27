package day9;

import testutil.Assert;

public class MergeIntervalsTest {
    public static void main(String[] args) {
        basicMerge();
        fullyContained();
        emptyInput();
        System.out.println("MergeIntervalsTest: all assertions passed");
    }

    static void basicMerge() {
        int[][] result = MergeIntervals.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}});
        Assert.deepEquals(new int[][]{{1, 6}, {8, 10}, {15, 18}}, result, "[1,3] and [2,6] merge into [1,6]");
    }

    static void fullyContained() {
        // Math.max on the end is what stops [2,3] from shrinking [1,10] to [1,3].
        int[][] result = MergeIntervals.merge(new int[][]{{1, 10}, {2, 3}});
        Assert.deepEquals(new int[][]{{1, 10}}, result, "a contained interval must not shrink the block");
    }

    static void emptyInput() {
        Assert.equals(0, MergeIntervals.merge(new int[][]{}).length, "no intervals in, none out");
    }
}
