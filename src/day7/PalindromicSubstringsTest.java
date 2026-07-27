package day7;

import testutil.Assert;

public class PalindromicSubstringsTest {
    public static void main(String[] args) {
        noRepeats();
        allSame();
        System.out.println("PalindromicSubstringsTest: all assertions passed");
    }

    static void noRepeats() {
        // Every single character counts as its own palindrome.
        Assert.equals(3, PalindromicSubstrings.countSubstrings("abc"), "a, b, c");
    }

    static void allSame() {
        Assert.equals(6, PalindromicSubstrings.countSubstrings("aaa"), "a, a, a, aa, aa, aaa");
    }
}
