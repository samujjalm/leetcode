package day8;

import testutil.Assert;

public class LongestCommonSubsequenceTest {
    public static void main(String[] args) {
        sharedSubsequence();
        nothingInCommon();
        System.out.println("LongestCommonSubsequenceTest: all assertions passed");
    }

    static void sharedSubsequence() {
        // "ace" is a subsequence of "abcde" — subsequences need not be contiguous.
        Assert.equals(3, LongestCommonSubsequence.longestCommonSubsequence("abcde", "ace"), "\"ace\"");
    }

    static void nothingInCommon() {
        Assert.equals(0, LongestCommonSubsequence.longestCommonSubsequence("abc", "def"), "no shared characters");
    }
}
