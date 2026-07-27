package day8;

import testutil.Assert;

public class BurstBalloonsTest {
    public static void main(String[] args) {
        classicCase();
        twoBalloons();
        System.out.println("BurstBalloonsTest: all assertions passed");
    }

    static void classicCase() {
        // The padded 1s at both ends are what let the last-burst balloon always
        // have well-defined neighbours.
        Assert.equals(167, BurstBalloons.maxCoins(new int[]{3, 1, 5, 8}), "best bursting order earns 167");
    }

    static void twoBalloons() {
        // Burst 1 first (1*1*5 = 5), then 5 (1*5*1 = 5) — total 10.
        Assert.equals(10, BurstBalloons.maxCoins(new int[]{1, 5}), "order matters even with two balloons");
    }
}
