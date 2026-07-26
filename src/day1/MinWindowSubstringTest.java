package day1;

import testutil.Assert;

public class MinWindowSubstringTest {
    public static void main(String[] args) {
        basicCase();
        noValidWindow();
        System.out.println("MinWindowSubstringTest: all assertions passed");
    }

    static void basicCase() {
        String result = new MinWindowSubstring().minWindow("ADOBECODEBANC", "ABC");
        Assert.equals("BANC", result, "shortest window covering A, B, and C");
    }

    static void noValidWindow() {
        String result = new MinWindowSubstring().minWindow("a", "aa");
        Assert.equals("", result, "s is too short to ever contain t");
    }
}
