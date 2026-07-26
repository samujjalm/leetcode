package day1;

import testutil.Assert;

public class LongestConsecutiveSequenceTest {
    public static void main(String[] args) {
        basicCase();
        emptyArray();
        System.out.println("LongestConsecutiveSequenceTest: all assertions passed");
    }

    static void basicCase() {
        int result = LongestConsecutiveSequence.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2});
        Assert.equals(4, result, "longest run is [1,2,3,4]");
    }

    static void emptyArray() {
        Assert.equals(0, LongestConsecutiveSequence.longestConsecutive(new int[]{}), "empty array has no run");
    }
}
