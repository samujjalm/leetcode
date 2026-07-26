package day1;

import java.util.HashSet;
import java.util.Set;

public class ValidSudoku {
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet<>();
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char val = board[r][c];
                if (val == '.') continue;
                // Encode the same value's row, column, and 3x3 box membership as
                // distinct keys so a collision on any one of them signals a conflict.
                String rowKey = "r" + r + val;
                String colKey = "c" + c + val;
                String boxKey = "b" + (r / 3) + (c / 3) + val;
                if (!seen.add(rowKey) || !seen.add(colKey) || !seen.add(boxKey)) {
                    return false;
                }
            }
        }
        return true;
    }
}
