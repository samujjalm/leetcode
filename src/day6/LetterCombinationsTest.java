package day6;

import java.util.Arrays;

import testutil.Assert;

public class LetterCombinationsTest {
    public static void main(String[] args) {
        twoDigits();
        emptyInput();
        System.out.println("LetterCombinationsTest: all assertions passed");
    }

    static void twoDigits() {
        Assert.equals(Arrays.asList("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"),
                LetterCombinations.letterCombinations("23"), "3 x 3 = 9 combinations");
    }

    static void emptyInput() {
        // An empty digit string yields NO combinations, not one empty string.
        Assert.isTrue(LetterCombinations.letterCombinations("").isEmpty(), "empty input yields an empty list");
    }
}
