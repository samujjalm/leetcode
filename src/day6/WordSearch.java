package day6;

public class WordSearch {
    public static boolean exist(char[][] board, String word) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (dfs(board, r, c, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean dfs(char[][] board, int r, int c, String word, int index) {
        // Every character matched — the whole word was found.
        if (index == word.length()) {
            return true;
        }
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length
                || board[r][c] != word.charAt(index)) {
            return false;
        }

        // Temporarily blank this cell so the current path can't reuse it.
        char original = board[r][c];
        board[r][c] = '#';
        boolean found = dfs(board, r + 1, c, word, index + 1)
                || dfs(board, r - 1, c, word, index + 1)
                || dfs(board, r, c + 1, word, index + 1)
                || dfs(board, r, c - 1, word, index + 1);
        // Restore it on the way out so other paths may still use this cell.
        board[r][c] = original;
        return found;
    }
}
