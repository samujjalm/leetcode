package day7;

import java.util.PriorityQueue;

public class MinCostConnectPoints {
    public static int minCostConnectPoints(int[][] points) {
        int n = points.length;
        if (n <= 1) {
            return 0;
        }

        // Prim's algorithm: grow one tree from an arbitrary start, repeatedly taking
        // the cheapest edge that reaches a point not yet in the tree.
        boolean[] inTree = new boolean[n];
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // cost, point
        heap.offer(new int[]{0, 0});
        int total = 0;
        int connected = 0;

        while (connected < n) {
            int[] cur = heap.poll();
            if (inTree[cur[1]]) {
                continue; // stale entry — this point joined the tree via a cheaper edge
            }
            inTree[cur[1]] = true;
            total += cur[0];
            connected++;
            // Every remaining point is a candidate: the graph is implicitly complete,
            // so edges are computed on demand rather than stored.
            for (int j = 0; j < n; j++) {
                if (!inTree[j]) {
                    int cost = Math.abs(points[cur[1]][0] - points[j][0])
                             + Math.abs(points[cur[1]][1] - points[j][1]);
                    heap.offer(new int[]{cost, j});
                }
            }
        }
        return total;
    }
}
