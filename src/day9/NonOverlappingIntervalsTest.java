package day9;

import testutil.Assert;

public class NonOverlappingIntervalsTest {
    public static void main(String[] args) {
        removeOne();
        allIdentical();
        touchingIsNotOverlapping();
        System.out.println("NonOverlappingIntervalsTest: all assertions passed");
    }

    static void removeOne() {
        Assert.equals(1, NonOverlappingIntervals.eraseOverlapIntervals(
                new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}), "removing [1,3] leaves three compatible intervals");
    }

    static void allIdentical() {
        Assert.equals(2, NonOverlappingIntervals.eraseOverlapIntervals(
                new int[][]{{1, 2}, {1, 2}, {1, 2}}), "keep one of three duplicates");
    }

    static void touchingIsNotOverlapping() {
        // start >= lastEnd, so [1,2] and [2,3] coexist and nothing is removed.
        Assert.equals(0, NonOverlappingIntervals.eraseOverlapIntervals(
                new int[][]{{1, 2}, {2, 3}}), "shared endpoints do not conflict");
    }
}
