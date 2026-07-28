package day10;

import testutil.Assert;

public class ReverseBitsTest {
    public static void main(String[] args) {
        classicCase();
        lowestBitBecomesSignBit();
        negativeInput();
        System.out.println("ReverseBitsTest: all assertions passed");
    }

    static void classicCase() {
        Assert.equals(964176192, ReverseBits.reverseBits(43261596), "the LeetCode example");
    }

    static void lowestBitBecomesSignBit() {
        // Reversing 000...001 gives 100...000, which as a signed Java int is
        // Integer.MIN_VALUE. The result being negative is correct, not a bug —
        // the problem treats the value as unsigned.
        Assert.equals(Integer.MIN_VALUE, ReverseBits.reverseBits(1), "bit 0 moves to bit 31");
    }

    static void negativeInput() {
        // -3 is 111...101; reversed it is 101...111. Only >>> makes this work — a
        // signed >> would feed in 1s from the sign and corrupt the result.
        Assert.equals(-1073741825, ReverseBits.reverseBits(-3), "unsigned shift is load-bearing");
    }
}
