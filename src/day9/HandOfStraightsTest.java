package day9;

import testutil.Assert;

public class HandOfStraightsTest {
    public static void main(String[] args) {
        groupsFormCleanly();
        sizeDoesNotDivide();
        pairs();
        System.out.println("HandOfStraightsTest: all assertions passed");
    }

    static void groupsFormCleanly() {
        Assert.isTrue(HandOfStraights.isNStraightHand(new int[]{1, 2, 3, 6, 2, 3, 4, 7, 8}, 3),
                "[1,2,3] [2,3,4] [6,7,8]");
    }

    static void sizeDoesNotDivide() {
        // 5 cards can never split into groups of 4 — caught before any grouping work.
        Assert.isFalse(HandOfStraights.isNStraightHand(new int[]{1, 2, 3, 4, 5}, 4), "5 is not divisible by 4");
    }

    static void pairs() {
        Assert.isTrue(HandOfStraights.isNStraightHand(new int[]{1, 2, 3, 4, 5, 6}, 2), "three consecutive pairs");
    }
}
