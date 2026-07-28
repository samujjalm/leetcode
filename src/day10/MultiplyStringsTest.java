package day10;

import testutil.Assert;

public class MultiplyStringsTest {
    public static void main(String[] args) {
        singleDigits();
        multiDigit();
        zeroShortCircuit();
        maximalCarries();
        System.out.println("MultiplyStringsTest: all assertions passed");
    }

    static void singleDigits() {
        Assert.equals("6", MultiplyStrings.multiply("2", "3"), "2 x 3");
    }

    static void multiDigit() {
        Assert.equals("56088", MultiplyStrings.multiply("123", "456"), "123 x 456");
    }

    static void zeroShortCircuit() {
        // Needed explicitly: the leading-zero trim would otherwise produce "".
        Assert.equals("0", MultiplyStrings.multiply("0", "123"), "anything times zero");
    }

    static void maximalCarries() {
        Assert.equals("998001", MultiplyStrings.multiply("999", "999"), "every position carries");
    }
}
