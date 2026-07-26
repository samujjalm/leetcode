package day2;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class GenerateParenthesesTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("GenerateParenthesesTest: all assertions passed");
    }

    static void basicCase() {
        List<String> expected = Arrays.asList("((()))", "(()())", "(())()", "()(())", "()()()");
        Assert.equals(expected, GenerateParentheses.generateParenthesis(3), "all well-formed combinations of 3 pairs");
    }
}
