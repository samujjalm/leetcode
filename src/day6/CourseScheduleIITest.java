package day6;

import testutil.Assert;

public class CourseScheduleIITest {
    public static void main(String[] args) {
        simpleChain();
        diamondOrder();
        cycleYieldsEmpty();
        System.out.println("CourseScheduleIITest: all assertions passed");
    }

    static void simpleChain() {
        Assert.arrayEquals(new int[]{0, 1}, CourseScheduleII.findOrder(2, new int[][]{{1, 0}}), "0 must precede 1");
    }

    static void diamondOrder() {
        int[] order = CourseScheduleII.findOrder(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}});
        Assert.arrayEquals(new int[]{0, 1, 2, 3}, order, "0 first, 3 last; the queue yields 1 before 2");
    }

    static void cycleYieldsEmpty() {
        // A cycle means no course ever reaches in-degree 0, so fewer than n get placed.
        Assert.arrayEquals(new int[]{}, CourseScheduleII.findOrder(2, new int[][]{{1, 0}, {0, 1}}),
                "an impossible schedule returns an empty array");
    }
}
