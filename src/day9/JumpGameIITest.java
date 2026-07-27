package day9;

import testutil.Assert;

public class JumpGameIITest {
    public static void main(String[] args) {
        twoJumps();
        zeroInPathStillTwo();
        alreadyThere();
        System.out.println("JumpGameIITest: all assertions passed");
    }

    static void twoJumps() {
        Assert.equals(2, JumpGameII.jump(new int[]{2, 3, 1, 1, 4}), "index 0 -> 1 -> 4");
    }

    static void zeroInPathStillTwo() {
        // A greedy "always jump as far as possible" would land on the 0 at index 2;
        // the level-by-level scan instead considers every index in the window.
        Assert.equals(2, JumpGameII.jump(new int[]{2, 3, 0, 1, 4}), "the window avoids the dead 0");
    }

    static void alreadyThere() {
        Assert.equals(0, JumpGameII.jump(new int[]{0}), "no jumps needed");
    }
}
