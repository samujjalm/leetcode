package day7;

import testutil.Assert;

public class HouseRobberTest {
    public static void main(String[] args) {
        basicCases();
        singleAndEmpty();
        System.out.println("HouseRobberTest: all assertions passed");
    }

    static void basicCases() {
        Assert.equals(4, HouseRobber.rob(new int[]{1, 2, 3, 1}), "rob houses 0 and 2");
        // Greedily taking the largest value first (9) would block 7 — the answer
        // needs 2+9+1=12 via the running-max recurrence, not a greedy pick.
        Assert.equals(12, HouseRobber.rob(new int[]{2, 7, 9, 3, 1}), "rob houses 0, 2 and 4");
    }

    static void singleAndEmpty() {
        Assert.equals(5, HouseRobber.rob(new int[]{5}), "one house");
        Assert.equals(0, HouseRobber.rob(new int[]{}), "no houses to rob");
    }
}
