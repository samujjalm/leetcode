package day10;

public class RotateImage {
    public static void rotate(int[][] matrix) {
        int n = matrix.length;
        // A 90-degree clockwise rotation factors into two simple in-place moves:
        // transpose (mirror across the main diagonal), then reverse each row.
        // Doing it this way avoids the four-way element cycling that is easy to
        // get wrong, and needs no extra matrix.
        for (int r = 0; r < n; r++) {
            // Start at c = r so each pair is swapped once, not twice (which would
            // undo the transpose and leave the matrix unchanged).
            for (int c = r + 1; c < n; c++) {
                int temp = matrix[r][c];
                matrix[r][c] = matrix[c][r];
                matrix[c][r] = temp;
            }
        }
        for (int[] row : matrix) {
            for (int left = 0, right = n - 1; left < right; left++, right--) {
                int temp = row[left];
                row[left] = row[right];
                row[right] = temp;
            }
        }
    }
}
