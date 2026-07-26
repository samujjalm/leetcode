package day2;

import java.util.Arrays;

public class CarFleet {
    public static int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) indices[i] = i;
        // Process from the car closest to the target backward.
        Arrays.sort(indices, (a, b) -> position[b] - position[a]);

        int fleets = 0;
        double lastArrival = -1;
        for (int idx : indices) {
            double arrival = (double) (target - position[idx]) / speed[idx];
            // A car that would arrive no later than the fleet ahead of it gets stuck
            // behind that fleet (it can't pass) instead of forming a new one.
            if (arrival > lastArrival) {
                fleets++;
                lastArrival = arrival;
            }
        }
        return fleets;
    }
}
