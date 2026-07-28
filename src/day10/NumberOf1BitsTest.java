package day10;

import testutil.Assert;

public class NumberOf1BitsTest {
    public static void main(String[] args) {
        basicCases();
        allBitsSet();
        zero();
        System.out.println("NumberOf1BitsTest: all assertions passed");
    }

    static void basicCases() {
        Assert.equals(3, NumberOf1Bits.hammingWeight(11), "1011 has three 1s");
        Assert.equals(1, NumberOf1Bits.hammingWeight(128), "a single high bit");
    }

    static void allBitsSet() {
        // -1 is all 32 bits set. The n &= (n-1) loop handles it because it never
        // right-shifts, so sign extension can't cause an infinite loop.
        Assert.equals(32, NumberOf1Bits.hammingWeight(-1), "-1 has all 32 bits set");
    }

    static void zero() {
        Assert.equals(0, NumberOf1Bits.hammingWeight(0), "no bits set");
    }
}
