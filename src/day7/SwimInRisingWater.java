package day7;

import java.util.PriorityQueue;

public class SwimInRisingWater {
    public static int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        // Dijkstra-flavoured: instead of summing edge weights, the "cost" of a path is
        // the MAXIMUM elevation along it, since the water must rise to the highest
        // point on the route. Always expanding the lowest such maximum finds the answer.
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // maxSoFar, r, c
        heap.offer(new int[]{grid[0][0], 0, 0});
        visited[0][0] = true;

        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            if (cur[1] == n - 1 && cur[2] == n - 1) {
                return cur[0];
            }
            for (int[] d : directions) {
                int nr = cur[1] + d[0];
                int nc = cur[2] + d[1];
                if (nr < 0 || nr >= n || nc < 0 || nc >= n || visited[nr][nc]) {
                    continue;
                }
                visited[nr][nc] = true;
                heap.offer(new int[]{Math.max(cur[0], grid[nr][nc]), nr, nc});
            }
        }
        return -1;
    }
}
