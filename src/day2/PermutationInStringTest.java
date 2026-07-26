package day2;

import testutil.Assert;

public class PermutationInStringTest {
    public static void main(String[] args) {
        containsPermutation();
        doesNotContainPermutation();
        System.out.println("PermutationInStringTest: all assertions passed");
    }

    static void containsPermutation() {
        Assert.isTrue(PermutationInString.checkInclusion("ab", "eidbaooo"), "\"ba\" is a permutation of \"ab\"");
    }

    static void doesNotContainPermutation() {
        Assert.isFalse(PermutationInString.checkInclusion("ab", "eidboaoo"), "no window is a permutation of \"ab\"");
    }
}
