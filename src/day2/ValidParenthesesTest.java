package day2;

import testutil.Assert;

public class ValidParenthesesTest {
    public static void main(String[] args) {
        validCase();
        invalidCase();
        System.out.println("ValidParenthesesTest: all assertions passed");
    }

    static void validCase() {
        Assert.isTrue(ValidParentheses.isValid("()[]{}"), "properly matched and nested brackets");
    }

    static void invalidCase() {
        Assert.isFalse(ValidParentheses.isValid("(]"), "mismatched bracket types");
    }
}
