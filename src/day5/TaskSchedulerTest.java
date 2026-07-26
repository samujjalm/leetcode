package day5;

import testutil.Assert;

public class TaskSchedulerTest {
    public static void main(String[] args) {
        idlingRequired();
        noCooldown();
        enoughVarietyToFillGaps();
        System.out.println("TaskSchedulerTest: all assertions passed");
    }

    static void idlingRequired() {
        char[] tasks = {'A', 'A', 'A', 'B', 'B', 'B'};
        Assert.equals(8, TaskScheduler.leastInterval(tasks, 2), "A B idle A B idle A B = 8 intervals");
    }

    static void noCooldown() {
        char[] tasks = {'A', 'A', 'A', 'B', 'B', 'B'};
        Assert.equals(6, TaskScheduler.leastInterval(tasks, 0), "with n=0 nothing waits, so it's just the task count");
    }

    static void enoughVarietyToFillGaps() {
        // Distinct tasks fill every idle slot, so the framework formula loses to
        // the raw task count — this is exactly why the Math.max is needed.
        char[] tasks = {'A', 'A', 'A', 'B', 'C', 'D'};
        Assert.equals(6, TaskScheduler.leastInterval(tasks, 1), "no idling needed — answer is the task count");
    }
}
