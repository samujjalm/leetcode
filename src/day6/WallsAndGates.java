package day6;

import java.util.LinkedList;
import java.util.Queue;

public class WallsAndGates {
    private static final int GATE = 0;
    private static final int WALL = -1;
    private static final int EMPTY = Integer.MAX_VALUE;

    public static void islandsAndTreasure(int[][] grid) {
        if (grid.length == 0) {
            return;
        }
        Queue<int[]> queue = new LinkedList<>();
        // Seed the queue with EVERY gate at once. This multi-source BFS expands all
        // gates in lockstep, so the first gate to reach a cell is the nearest one —
        // no need to run a separate search per gate and take the minimum.
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == GATE) {
                    queue.offer(new int[]{r, c});
                }
            }
        }

        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] d : directions) {
                int nr = cell[0] + d[0];
                int nc = cell[1] + d[1];
                // Only EMPTY cells are updated: walls are skipped, and an already-filled
                // cell was reached earlier by a closer gate, so it must not be overwritten.
                if (nr < 0 || nr >= grid.length || nc < 0 || nc >= grid[0].length
                        || grid[nr][nc] != EMPTY) {
                    continue;
                }
                grid[nr][nc] = grid[cell[0]][cell[1]] + 1;
                queue.offer(new int[]{nr, nc});
            }
        }
    }
}
