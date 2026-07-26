package day2;

import testutil.Assert;

public class EvaluateRPNTest {
    public static void main(String[] args) {
        basicCase();
        divisionCase();
        System.out.println("EvaluateRPNTest: all assertions passed");
    }

    static void basicCase() {
        String[] tokens = {"2", "1", "+", "3", "*"};
        Assert.equals(9, EvaluateRPN.evalRPN(tokens), "(2 + 1) * 3");
    }

    static void divisionCase() {
        String[] tokens = {"4", "13", "5", "/", "+"};
        Assert.equals(6, EvaluateRPN.evalRPN(tokens), "4 + (13 / 5) using integer division");
    }
}
