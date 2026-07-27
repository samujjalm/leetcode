package day9;

import testutil.Assert;

public class GasStationTest {
    public static void main(String[] args) {
        uniqueStart();
        impossibleLoop();
        System.out.println("GasStationTest: all assertions passed");
    }

    static void uniqueStart() {
        Assert.equals(3, GasStation.canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2}),
                "only index 3 completes the circuit");
    }

    static void impossibleLoop() {
        // Total gas is less than total cost, caught before the second pass runs.
        Assert.equals(-1, GasStation.canCompleteCircuit(new int[]{2, 3, 4}, new int[]{3, 4, 3}),
                "the loop consumes more than it supplies");
    }
}
