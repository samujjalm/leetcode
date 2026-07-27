package day8;

import testutil.Assert;

public class CoinChangeTest {
    public static void main(String[] args) {
        basicCase();
        impossibleAmount();
        zeroAmount();
        System.out.println("CoinChangeTest: all assertions passed");
    }

    static void basicCase() {
        Assert.equals(3, CoinChange.coinChange(new int[]{1, 2, 5}, 11), "5+5+1 uses the fewest coins");
    }

    static void impossibleAmount() {
        // The amount+1 sentinel survives untouched, which is how -1 is detected.
        Assert.equals(-1, CoinChange.coinChange(new int[]{2}, 3), "odd amount from even coins is impossible");
    }

    static void zeroAmount() {
        Assert.equals(0, CoinChange.coinChange(new int[]{1}, 0), "zero coins make zero");
    }
}
