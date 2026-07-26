package day6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PacificAtlanticWaterFlow {
    public static List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        if (heights.length == 0) {
            return result;
        }
        int rows = heights.length;
        int cols = heights[0].length;
        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        // Search BACKWARD from each ocean's edge, walking only to neighbours that are
        // at least as high. That reverses the flow question ("can this cell reach the
        // ocean?") into "can the ocean reach this cell?", which one DFS per ocean
        // answers for every cell at once instead of running a search per cell.
        for (int r = 0; r < rows; r++) {
            dfs(heights, r, 0, pacific);            // left edge → Pacific
            dfs(heights, r, cols - 1, atlantic);    // right edge → Atlantic
        }
        for (int c = 0; c < cols; c++) {
            dfs(heights, 0, c, pacific);            // top edge → Pacific
            dfs(heights, rows - 1, c, atlantic);    // bottom edge → Atlantic
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    result.add(Arrays.asList(r, c));
                }
            }
        }
        return result;
    }

    private static void dfs(int[][] heights, int r, int c, boolean[][] reached) {
        reached[r][c] = true;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] d : directions) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr < 0 || nr >= heights.length || nc < 0 || nc >= heights[0].length
                    || reached[nr][nc]
                    // Going uphill (or level) backward means water could flow downhill forward.
                    || heights[nr][nc] < heights[r][c]) {
                continue;
            }
            dfs(heights, nr, nc, reached);
        }
    }
}
