package day8;

import testutil.Assert;

public class DistinctSubsequencesTest {
    public static void main(String[] args) {
        repeatedLetters();
        scatteredMatches();
        System.out.println("DistinctSubsequencesTest: all assertions passed");
    }

    static void repeatedLetters() {
        // Three ways to choose which two of the three b's spell "rabbit".
        Assert.equals(3, DistinctSubsequences.numDistinct("rabbbit", "rabbit"), "three choices of b-pair");
    }

    static void scatteredMatches() {
        Assert.equals(5, DistinctSubsequences.numDistinct("babgbag", "bag"), "five distinct subsequences spell bag");
    }
}
