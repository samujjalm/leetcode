package day9;

import testutil.Assert;

public class ValidParenthesisStringTest {
    public static void main(String[] args) {
        starAsEmpty();
        starAsOpenParen();
        wrongOrder();
        emptyString();
        System.out.println("ValidParenthesisStringTest: all assertions passed");
    }

    static void starAsEmpty() {
        Assert.isTrue(ValidParenthesisString.checkValidString("(*)"), "* can be empty");
    }

    static void starAsOpenParen() {
        Assert.isTrue(ValidParenthesisString.checkValidString("(*))"), "* becomes '(' to balance the extra ')'");
    }

    static void wrongOrder() {
        // high drops below 0 immediately, so no assignment of stars can save it.
        Assert.isFalse(ValidParenthesisString.checkValidString(")("), "a leading ')' is unfixable");
    }

    static void emptyString() {
        Assert.isTrue(ValidParenthesisString.checkValidString(""), "empty is trivially balanced");
    }
}
