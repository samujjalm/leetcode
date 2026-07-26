package day6;

public class SurroundedRegions {
    public static void solve(char[][] board) {
        if (board.length == 0) {
            return;
        }
        int rows = board.length;
        int cols = board[0].length;

        // Instead of trying to prove a region IS surrounded, find the ones that
        // provably are NOT: anything reachable from a border 'O'. Mark those as safe,
        // then everything still 'O' must be enclosed.
        for (int r = 0; r < rows; r++) {
            markSafe(board, r, 0);
            markSafe(board, r, cols - 1);
        }
        for (int c = 0; c < cols; c++) {
            markSafe(board, 0, c);
            markSafe(board, rows - 1, c);
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';  // enclosed — capture it
                } else if (board[r][c] == 'S') {
                    board[r][c] = 'O';  // border-connected — restore it
                }
            }
        }
    }

    private static void markSafe(char[][] board, int r, int c) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != 'O') {
            return;
        }
        board[r][c] = 'S'; // temporary sentinel distinguishing "safe" from "enclosed"
        markSafe(board, r + 1, c);
        markSafe(board, r - 1, c);
        markSafe(board, r, c + 1);
        markSafe(board, r, c - 1);
    }
}
