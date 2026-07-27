package day7;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class NetworkDelayTime {
    public static int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] t : times) {
            graph.get(t[0]).add(new int[]{t[1], t[2]}); // neighbour, weight
        }

        // Dijkstra: always expand the closest unfinalized node. Because all weights
        // are non-negative, the first time a node is polled its distance is final.
        int[] dist = new int[n + 1];
        java.util.Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[1] - b[1]); // node, dist
        heap.offer(new int[]{k, 0});
        int visited = 0;
        int slowest = 0;

        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            // A stale heap entry: this node was already finalized via a shorter path.
            if (cur[1] > dist[cur[0]]) {
                continue;
            }
            visited++;
            slowest = cur[1]; // polled in non-decreasing order, so this is the max so far
            for (int[] edge : graph.get(cur[0])) {
                int nd = cur[1] + edge[1];
                if (nd < dist[edge[0]]) {
                    dist[edge[0]] = nd;
                    heap.offer(new int[]{edge[0], nd});
                }
            }
        }
        // Every node must be reachable, otherwise the signal never fully propagates.
        return visited == n ? slowest : -1;
    }
}
