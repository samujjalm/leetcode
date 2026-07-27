package day9;

public class GasStation {
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalSurplus = 0;
        for (int i = 0; i < gas.length; i++) {
            totalSurplus += gas[i] - cost[i];
        }
        // If the whole loop consumes more than it supplies, no start can work.
        if (totalSurplus < 0) {
            return -1;
        }

        // One pass suffices: whenever the running tank dips below zero, every start
        // from `start` up to i is doomed, so the next candidate is i+1 with a reset
        // tank. This returns the SMALLEST valid start. (LeetCode guarantees the answer
        // is unique, but that is an input promise, not a property of the problem: with
        // a strictly positive total surplus several starts can work — e.g. gas=[4,3],
        // cost=[0,1] admits both 0 and 1. Uniqueness is automatic only when the total
        // surplus is exactly 0.)
        int start = 0;
        int tank = 0;
        for (int i = 0; i < gas.length; i++) {
            tank += gas[i] - cost[i];
            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }
        return start;
    }
}
