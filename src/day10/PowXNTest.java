package day10;

import testutil.Assert;

public class PowXNTest {
    public static void main(String[] args) {
        positiveExponent();
        negativeExponent();
        zeroExponent();
        integerMinValueExponent();
        System.out.println("PowXNTest: all assertions passed");
    }

    static void positiveExponent() {
        Assert.equals(1024.0, PowXN.myPow(2, 10), "2^10");
    }

    static void negativeExponent() {
        Assert.equals(0.25, PowXN.myPow(2, -2), "2^-2 reciprocates the base");
    }

    static void zeroExponent() {
        Assert.equals(1.0, PowXN.myPow(5, 0), "anything to the 0 is 1");
    }

    static void integerMinValueExponent() {
        // The reason the exponent is widened to long before negating: -MIN_VALUE
        // overflows back to MIN_VALUE as an int, which would keep it negative.
        Assert.equals(1.0, PowXN.myPow(1, Integer.MIN_VALUE), "1 to any power is 1");
        Assert.equals(0.0, PowXN.myPow(2, Integer.MIN_VALUE), "2^-2147483648 underflows to 0.0");
    }
}
