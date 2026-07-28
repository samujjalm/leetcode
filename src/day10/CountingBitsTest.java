package day10;

import testutil.Assert;

public class CountingBitsTest {
    public static void main(String[] args) {
        upToFive();
        zeroOnly();
        System.out.println("CountingBitsTest: all assertions passed");
    }

    static void upToFive() {
        // bits(i) = bits(i >> 1) + (i & 1); i >> 1 is always already computed.
        Assert.arrayEquals(new int[]{0, 1, 1, 2, 1, 2}, CountingBits.countBits(5), "0 through 5");
    }

    static void zeroOnly() {
        Assert.arrayEquals(new int[]{0}, CountingBits.countBits(0), "n=0 returns just [0]");
    }
}
