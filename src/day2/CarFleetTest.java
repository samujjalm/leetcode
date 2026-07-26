package day2;

import testutil.Assert;

public class CarFleetTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("CarFleetTest: all assertions passed");
    }

    static void basicCase() {
        int target = 12;
        int[] position = {10, 8, 0, 5, 3};
        int[] speed = {2, 4, 1, 1, 3};
        Assert.equals(3, CarFleet.carFleet(target, position, speed), "cars merge into 3 fleets");
    }
}
