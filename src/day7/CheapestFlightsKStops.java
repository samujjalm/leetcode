package day7;

import java.util.Arrays;

public class CheapestFlightsKStops {
    public static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] cost = new int[n];
        Arrays.fill(cost, Integer.MAX_VALUE);
        cost[src] = 0;

        // Bellman-Ford, bounded to k+1 rounds. Dijkstra fails here because the cheapest
        // route may use too many stops — the constraint is on hop COUNT, not price, so
        // the search must be organised by number of hops instead of by cost.
        for (int round = 0; round <= k; round++) {
            // Relax from a SNAPSHOT of the previous round, so each round adds exactly
            // one hop. Relaxing in place would let a path gain several hops per round.
            int[] next = cost.clone();
            for (int[] f : flights) {
                if (cost[f[0]] == Integer.MAX_VALUE) {
                    continue;
                }
                next[f[1]] = Math.min(next[f[1]], cost[f[0]] + f[2]);
            }
            cost = next;
        }
        return cost[dst] == Integer.MAX_VALUE ? -1 : cost[dst];
    }
}
