package day9;

import testutil.Assert;

public class JumpGameTest {
    public static void main(String[] args) {
        reachable();
        blockedByZero();
        singleElement();
        System.out.println("JumpGameTest: all assertions passed");
    }

    static void reachable() {
        Assert.isTrue(JumpGame.canJump(new int[]{2, 3, 1, 1, 4}), "the goal slides all the way to 0");
    }

    static void blockedByZero() {
        // Index 3 holds 0 and every earlier index stops short of it.
        Assert.isFalse(JumpGame.canJump(new int[]{3, 2, 1, 0, 4}), "the 0 at index 3 is unavoidable");
    }

    static void singleElement() {
        // Already at the last index, so no jump is needed even though nums[0] is 0.
        Assert.isTrue(JumpGame.canJump(new int[]{0}), "start is already the goal");
    }
}
