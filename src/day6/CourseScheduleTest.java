package day6;

import testutil.Assert;

public class CourseScheduleTest {
    public static void main(String[] args) {
        finishable();
        cycleBlocksCompletion();
        noPrerequisites();
        diamondIsNotACycle();
        System.out.println("CourseScheduleTest: all assertions passed");
    }

    static void finishable() {
        Assert.isTrue(CourseSchedule.canFinish(2, new int[][]{{1, 0}}), "take 0 then 1");
    }

    static void cycleBlocksCompletion() {
        Assert.isFalse(CourseSchedule.canFinish(2, new int[][]{{1, 0}, {0, 1}}), "mutual prerequisites are impossible");
    }

    static void noPrerequisites() {
        Assert.isTrue(CourseSchedule.canFinish(3, new int[][]{}), "independent courses are always finishable");
    }

    static void diamondIsNotACycle() {
        // 3 depends on both 1 and 2, which both depend on 0. Node 0 gets revisited via
        // a second path — a DONE node, not a cycle. A plain visited flag would be fine
        // here, but the three-state check is what keeps this from being misread.
        Assert.isTrue(CourseSchedule.canFinish(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}),
                "a re-visited finished node is not a cycle");
    }
}
