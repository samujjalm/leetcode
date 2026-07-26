package day1;

import testutil.Assert;

public class CharacterReplacementTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("CharacterReplacementTest: all assertions passed");
    }

    static void basicCase() {
        int result = new CharacterReplacement().characterReplacement("ABAB", 2);
        Assert.equals(4, result, "replacing 2 characters can make the whole string one letter");
    }
}
