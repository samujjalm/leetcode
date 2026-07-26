package day2;

import testutil.Assert;

public class KokoEatingBananasTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("KokoEatingBananasTest: all assertions passed");
    }

    static void basicCase() {
        int[] piles = {3, 6, 7, 11};
        Assert.equals(4, KokoEatingBananas.minEatingSpeed(piles, 8), "minimum speed to finish within 8 hours");
    }
}
