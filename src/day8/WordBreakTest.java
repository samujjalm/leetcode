package day8;

import java.util.Arrays;

import testutil.Assert;

public class WordBreakTest {
    public static void main(String[] args) {
        segmentable();
        notSegmentable();
        System.out.println("WordBreakTest: all assertions passed");
    }

    static void segmentable() {
        Assert.isTrue(WordBreak.wordBreak("leetcode", Arrays.asList("leet", "code")), "leet + code");
    }

    static void notSegmentable() {
        // A greedy longest-match would take "cats" then stall on "andog"; the DP
        // considers every split point, and none of them works.
        Assert.isFalse(WordBreak.wordBreak("catsandog",
                Arrays.asList("cats", "dog", "sand", "and", "cat")), "no split covers the whole string");
    }
}
