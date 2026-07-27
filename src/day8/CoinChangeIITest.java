package day8;

import testutil.Assert;

public class CoinChangeIITest {
    public static void main(String[] args) {
        combinationsNotPermutations();
        impossible();
        zeroAmount();
        System.out.println("CoinChangeIITest: all assertions passed");
    }

    static void combinationsNotPermutations() {
        // 5, 2+2+1, 2+1+1+1, 1x5 — four COMBINATIONS. If the loops were swapped this
        // would count orderings too and return a much larger number.
        Assert.equals(4, CoinChangeII.change(5, new int[]{1, 2, 5}), "four distinct combinations");
    }

    static void impossible() {
        Assert.equals(0, CoinChangeII.change(3, new int[]{2}), "odd amount from a single even coin");
    }

    static void zeroAmount() {
        Assert.equals(1, CoinChangeII.change(0, new int[]{1}), "exactly one way to pick nothing");
    }
}
