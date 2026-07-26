package day2;

import testutil.Assert;

public class LongestSubstringWithoutRepeatingTest {
    public static void main(String[] args) {
        basicCase();
        allSameCharacter();
        System.out.println("LongestSubstringWithoutRepeatingTest: all assertions passed");
    }

    static void basicCase() {
        Assert.equals(3, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("abcabcbb"), "\"abc\" is the longest run");
    }

    static void allSameCharacter() {
        Assert.equals(1, LongestSubstringWithoutRepeating.lengthOfLongestSubstring("bbbbb"), "every window can only hold one 'b'");
    }
}
