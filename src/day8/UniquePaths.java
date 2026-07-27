package day8;

public class UniquePaths {
    public static int uniquePaths(int m, int n) {
        // Every cell is reached only from above or from the left, so
        // paths(r,c) = paths(r-1,c) + paths(r,c-1).
        // Only the previous row is ever needed, so one row of storage suffices.
        int[] row = new int[n];
        java.util.Arrays.fill(row, 1); // top row: exactly one path (keep going right)

        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                // row[c] still holds the value from the row above; row[c-1] was already
                // updated for this row. Their sum is exactly the recurrence.
                row[c] = row[c] + row[c - 1];
            }
        }
        return row[n - 1];
    }
}
