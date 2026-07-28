package day10;

import testutil.Assert;

public class DetectSquaresTest {
    public static void main(String[] args) {
        basicSequence();
        duplicatesMultiply();
        System.out.println("DetectSquaresTest: all assertions passed");
    }

    static void basicSequence() {
        DetectSquares ds = new DetectSquares();
        ds.add(new int[]{3, 10});
        ds.add(new int[]{11, 2});
        ds.add(new int[]{3, 2});
        Assert.equals(1, ds.count(new int[]{11, 10}), "one square with (11,10) as a corner");
        Assert.equals(0, ds.count(new int[]{14, 8}), "no square uses (14,8)");
    }

    static void duplicatesMultiply() {
        // A repeated point is a genuinely distinct corner choice, so counts multiply
        // rather than being deduplicated — this is why a set would be wrong.
        DetectSquares ds = new DetectSquares();
        ds.add(new int[]{3, 10});
        ds.add(new int[]{11, 2});
        ds.add(new int[]{3, 2});
        ds.add(new int[]{11, 2});
        Assert.equals(2, ds.count(new int[]{11, 10}), "the duplicate corner doubles the count");
    }
}
