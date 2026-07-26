package day6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueens {
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }
        // Placing exactly one queen per row makes row conflicts impossible by
        // construction, so only columns and the two diagonals need tracking.
        boolean[] cols = new boolean[n];
        boolean[] diagonal = new boolean[2 * n - 1];      // r + c is constant along "/"
        boolean[] antiDiagonal = new boolean[2 * n - 1];  // r - c is constant along "\"
        backtrack(0, n, board, cols, diagonal, antiDiagonal, result);
        return result;
    }

    private static void backtrack(int row, int n, char[][] board, boolean[] cols,
                                  boolean[] diagonal, boolean[] antiDiagonal,
                                  List<List<String>> result) {
        if (row == n) {
            List<String> layout = new ArrayList<>();
            for (char[] r : board) {
                layout.add(new String(r));
            }
            result.add(layout);
            return;
        }
        for (int col = 0; col < n; col++) {
            int d = row + col;
            int ad = row - col + n - 1; // shifted to stay non-negative
            if (cols[col] || diagonal[d] || antiDiagonal[ad]) {
                continue;
            }
            cols[col] = diagonal[d] = antiDiagonal[ad] = true;
            board[row][col] = 'Q';
            backtrack(row + 1, n, board, cols, diagonal, antiDiagonal, result);
            board[row][col] = '.';
            cols[col] = diagonal[d] = antiDiagonal[ad] = false;
        }
    }
}
