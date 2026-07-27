package day7;

import testutil.Assert;

public class LongestPalindromicSubstringTest {
    public static void main(String[] args) {
        oddCentre();
        evenCentre();
        singleCharacter();
        System.out.println("LongestPalindromicSubstringTest: all assertions passed");
    }

    static void oddCentre() {
        // "aba" is equally valid; this implementation finds "bab" first.
        Assert.equals("bab", LongestPalindromicSubstring.longestPalindrome("babad"), "odd-length centre");
    }

    static void evenCentre() {
        Assert.equals("bb", LongestPalindromicSubstring.longestPalindrome("cbbd"), "even-length centre");
    }

    static void singleCharacter() {
        Assert.equals("a", LongestPalindromicSubstring.longestPalindrome("a"), "one character is a palindrome");
    }
}
