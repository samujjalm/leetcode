package day10;

import testutil.Assert;

public class HappyNumberTest {
    public static void main(String[] args) {
        happy();
        cycles();
        alreadyOne();
        System.out.println("HappyNumberTest: all assertions passed");
    }

    static void happy() {
        Assert.isTrue(HappyNumber.isHappy(19), "19 -> 82 -> 68 -> 100 -> 1");
        Assert.isTrue(HappyNumber.isHappy(7), "7 eventually reaches 1");
    }

    static void cycles() {
        // 2 enters the 4-16-37-58-89-145-42-20 loop, which slow/fast detects.
        Assert.isFalse(HappyNumber.isHappy(2), "2 falls into a cycle");
    }

    static void alreadyOne() {
        Assert.isTrue(HappyNumber.isHappy(1), "1 is happy by definition");
    }
}
