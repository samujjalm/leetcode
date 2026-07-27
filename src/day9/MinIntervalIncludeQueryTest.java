package day9;

import testutil.Assert;

public class MinIntervalIncludeQueryTest {
    public static void main(String[] args) {
        basicCase();
        uncoveredQueryYieldsMinusOne();
        System.out.println("MinIntervalIncludeQueryTest: all assertions passed");
    }

    static void basicCase() {
        int[][] intervals = {{1, 4}, {2, 4}, {3, 6}, {4, 4}};
        int[] result = MinIntervalIncludeQuery.minInterval(intervals, new int[]{2, 3, 4, 5});
        // Answers are written back in ORIGINAL query order despite being processed sorted.
        Assert.arrayEquals(new int[]{3, 3, 1, 4}, result, "smallest covering interval size per query");
    }

    static void uncoveredQueryYieldsMinusOne() {
        int[][] intervals = {{2, 3}, {2, 5}, {1, 8}, {20, 25}};
        int[] result = MinIntervalIncludeQuery.minInterval(intervals, new int[]{2, 19, 5, 22});
        Assert.arrayEquals(new int[]{2, -1, 4, 6}, result, "query 19 falls in no interval");
    }
}
