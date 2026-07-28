package day10;

import testutil.Assert;

public class ReverseIntegerTest {
    public static void main(String[] args) {
        positiveAndNegative();
        trailingZerosVanish();
        overflowReturnsZero();
        System.out.println("ReverseIntegerTest: all assertions passed");
    }

    static void positiveAndNegative() {
        Assert.equals(321, ReverseInteger.reverse(123), "123 reversed");
        // Java's % keeps the sign, so negatives need no special handling.
        Assert.equals(-321, ReverseInteger.reverse(-123), "-123 reversed");
    }

    static void trailingZerosVanish() {
        Assert.equals(21, ReverseInteger.reverse(120), "120 becomes 21, not 021");
    }

    static void overflowReturnsZero() {
        // Reversing these would exceed the 32-bit range, and the check must happen
        // BEFORE the multiply — once an int overflows the evidence is gone.
        Assert.equals(0, ReverseInteger.reverse(1534236469), "reversal overflows the positive bound");
        Assert.equals(0, ReverseInteger.reverse(Integer.MIN_VALUE), "MIN_VALUE cannot be reversed");
    }
}
