package day10;

import testutil.Assert;

public class SumOfTwoIntegersTest {
    public static void main(String[] args) {
        positives();
        mixedSigns();
        negatives();
        withZero();
        System.out.println("SumOfTwoIntegersTest: all assertions passed");
    }

    static void positives() {
        Assert.equals(3, SumOfTwoIntegers.getSum(1, 2), "1 + 2");
        Assert.equals(5, SumOfTwoIntegers.getSum(2, 3), "2 + 3");
    }

    static void mixedSigns() {
        // Two's complement means the same XOR/carry loop handles signs with no
        // special-casing — the carry simply propagates off the top and is discarded.
        Assert.equals(0, SumOfTwoIntegers.getSum(-1, 1), "-1 + 1");
        Assert.equals(-2, SumOfTwoIntegers.getSum(-5, 3), "-5 + 3");
    }

    static void negatives() {
        Assert.equals(-5, SumOfTwoIntegers.getSum(-2, -3), "-2 + -3");
    }

    static void withZero() {
        Assert.equals(7, SumOfTwoIntegers.getSum(7, 0), "adding 0 exits the loop immediately");
    }
}
