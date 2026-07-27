package day8;

public class LongestIncreasingPathMatrix {
    public static int longestIncreasingPath(int[][] matrix) {
        if (matrix.length == 0) {
            return 0;
        }
        int rows = matrix.length;
        int cols = matrix[0].length;
        // memo[r][c] = longest strictly increasing path STARTING at (r, c).
        // No visited-set is needed: because every step must strictly increase, a path
        // can never revisit a cell, so the graph is acyclic and memoisation is safe.
        int[][] memo = new int[rows][cols];

        int best = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                best = Math.max(best, dfs(matrix, r, c, memo));
            }
        }
        return best;
    }

    private static int dfs(int[][] matrix, int r, int c, int[][] memo) {
        if (memo[r][c] != 0) {
            return memo[r][c];
        }
        int best = 1; // the cell itself
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] d : directions) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr < 0 || nr >= matrix.length || nc < 0 || nc >= matrix[0].length
                    || matrix[nr][nc] <= matrix[r][c]) {
                continue;
            }
            best = Math.max(best, 1 + dfs(matrix, nr, nc, memo));
        }
        memo[r][c] = best;
        return best;
    }
}
