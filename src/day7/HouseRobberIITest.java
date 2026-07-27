package day7;

import testutil.Assert;

public class HouseRobberIITest {
    public static void main(String[] args) {
        circleBlocksFirstAndLast();
        singleHouse();
        System.out.println("HouseRobberIITest: all assertions passed");
    }

    static void circleBlocksFirstAndLast() {
        // [2,3,2]: robbing both 2s would be 4, but they are adjacent in a circle,
        // so the best legal haul is the single 3.
        Assert.equals(3, HouseRobberII.rob(new int[]{2, 3, 2}), "first and last are neighbours");
        Assert.equals(4, HouseRobberII.rob(new int[]{1, 2, 3, 1}), "rob houses 0 and 2");
    }

    static void singleHouse() {
        // The two-range split would produce empty ranges here, so this needs its own guard.
        Assert.equals(3, HouseRobberII.rob(new int[]{3}), "a lone house has no neighbour to clash with");
    }
}
