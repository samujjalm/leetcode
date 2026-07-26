package day6;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class NQueensTest {
    public static void main(String[] args) {
        fourQueens();
        oneQueen();
        noSolutionForThree();
        System.out.println("NQueensTest: all assertions passed");
    }

    static void fourQueens() {
        List<List<String>> expected = Arrays.asList(
                Arrays.asList(".Q..", "...Q", "Q...", "..Q."),
                Arrays.asList("..Q.", "Q...", "...Q", ".Q..")
        );
        Assert.equals(expected, NQueens.solveNQueens(4), "the two distinct 4-queens layouts");
    }

    static void oneQueen() {
        Assert.equals(1, NQueens.solveNQueens(1).size(), "a 1x1 board trivially holds one queen");
    }

    static void noSolutionForThree() {
        // n=2 and n=3 are famously unsolvable — the diagonals always collide.
        Assert.isTrue(NQueens.solveNQueens(3).isEmpty(), "no valid 3-queens placement exists");
        Assert.isTrue(NQueens.solveNQueens(2).isEmpty(), "no valid 2-queens placement exists");
    }
}
