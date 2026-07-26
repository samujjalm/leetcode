package day1;

import testutil.Assert;

public class ValidPalindromeTest {
    public static void main(String[] args) {
        isPalindrome();
        notPalindrome();
        System.out.println("ValidPalindromeTest: all assertions passed");
    }

    static void isPalindrome() {
        Assert.isTrue(ValidPalindrome.isPalindrome("A man, a plan, a canal: Panama"), "should be a palindrome");
    }

    static void notPalindrome() {
        Assert.isFalse(ValidPalindrome.isPalindrome("race a car"), "should not be a palindrome");
    }
}
