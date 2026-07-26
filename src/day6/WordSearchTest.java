package day6;

import testutil.Assert;

public class WordSearchTest {
    public static void main(String[] args) {
        wordPresent();
        wordAbsentDueToCellReuse();
        System.out.println("WordSearchTest: all assertions passed");
    }

    static char[][] board() {
        return new char[][]{
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
    }

    static void wordPresent() {
        Assert.isTrue(WordSearch.exist(board(), "ABCCED"), "ABCCED snakes through adjacent cells");
    }

    static void wordAbsentDueToCellReuse() {
        // "ABCB" would need to visit the 'B' at (0,1) twice — the '#' marking forbids it.
        Assert.isFalse(WordSearch.exist(board(), "ABCB"), "a cell cannot be reused within one path");
    }
}
