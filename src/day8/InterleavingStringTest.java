package day8;

import testutil.Assert;

public class InterleavingStringTest {
    public static void main(String[] args) {
        validInterleaving();
        invalidInterleaving();
        allEmpty();
        lengthMismatch();
        System.out.println("InterleavingStringTest: all assertions passed");
    }

    static void validInterleaving() {
        Assert.isTrue(InterleavingString.isInterleave("aabcc", "dbbca", "aadbbcbcac"), "a valid weave exists");
    }

    static void invalidInterleaving() {
        // Same two sources, but this target cannot be woven from them.
        Assert.isFalse(InterleavingString.isInterleave("aabcc", "dbbca", "aadbbbaccc"), "no valid weave");
    }

    static void allEmpty() {
        Assert.isTrue(InterleavingString.isInterleave("", "", ""), "three empty strings interleave trivially");
    }

    static void lengthMismatch() {
        // Caught by the up-front length check before any table is built.
        Assert.isFalse(InterleavingString.isInterleave("a", "b", "abc"), "lengths must add up exactly");
    }
}
