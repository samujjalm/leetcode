package day9;

import testutil.Assert;

public class InsertIntervalTest {
    public static void main(String[] args) {
        mergesOne();
        mergesSeveral();
        emptyInput();
        System.out.println("InsertIntervalTest: all assertions passed");
    }

    static void mergesOne() {
        int[][] result = InsertInterval.insert(new int[][]{{1, 3}, {6, 9}}, new int[]{2, 5});
        Assert.deepEquals(new int[][]{{1, 5}, {6, 9}}, result, "[2,5] absorbs [1,3]");
    }

    static void mergesSeveral() {
        int[][] intervals = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        int[][] result = InsertInterval.insert(intervals, new int[]{4, 8});
        Assert.deepEquals(new int[][]{{1, 2}, {3, 10}, {12, 16}}, result, "[4,8] swallows three intervals");
    }

    static void emptyInput() {
        int[][] result = InsertInterval.insert(new int[][]{}, new int[]{5, 7});
        Assert.deepEquals(new int[][]{{5, 7}}, result, "inserting into nothing yields just the new interval");
    }
}
