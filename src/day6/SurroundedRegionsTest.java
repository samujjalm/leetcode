package day6;

import testutil.Assert;

public class SurroundedRegionsTest {
    public static void main(String[] args) {
        basicCase();
        borderRegionSurvives();
        System.out.println("SurroundedRegionsTest: all assertions passed");
    }

    static void basicCase() {
        char[][] board = {
                {'X', 'X', 'X', 'X'},
                {'X', 'O', 'O', 'X'},
                {'X', 'X', 'O', 'X'},
                {'X', 'O', 'X', 'X'}
        };
        SurroundedRegions.solve(board);
        char[][] expected = {
                {'X', 'X', 'X', 'X'},
                {'X', 'X', 'X', 'X'},
                {'X', 'X', 'X', 'X'},
                {'X', 'O', 'X', 'X'}
        };
        // The interior region is captured; the bottom-row 'O' touches the border and survives.
        Assert.deepEquals(expected, board, "enclosed region flipped, border-connected one kept");
    }

    static void borderRegionSurvives() {
        char[][] board = {{'O', 'O'}, {'O', 'O'}};
        SurroundedRegions.solve(board);
        char[][] expected = {{'O', 'O'}, {'O', 'O'}};
        Assert.deepEquals(expected, board, "every cell touches the border, so nothing is captured");
    }
}
