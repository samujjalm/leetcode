package day1;

import testutil.Assert;

public class ValidAnagramTest {
    public static void main(String[] args) {
        isAnagram();
        notAnagram();
        System.out.println("ValidAnagramTest: all assertions passed");
    }

    static void isAnagram() {
        Assert.isTrue(ValidAnagram.isAnagram("anagram", "nagaram"), "should be an anagram");
    }

    static void notAnagram() {
        Assert.isFalse(ValidAnagram.isAnagram("rat", "car"), "should not be an anagram");
    }
}
