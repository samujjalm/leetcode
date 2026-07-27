package day7;

import testutil.Assert;

public class AlienDictionaryTest {
    public static void main(String[] args) {
        derivesOrder();
        prefixAfterLongerWordIsInvalid();
        twoLetters();
        System.out.println("AlienDictionaryTest: all assertions passed");
    }

    static void derivesOrder() {
        Assert.equals("wertf", AlienDictionary.foreignDictionary(
                new String[]{"wrt", "wrf", "er", "ett", "rftt"}), "topological order of the alien alphabet");
    }

    static void prefixAfterLongerWordIsInvalid() {
        // "abc" cannot sort before its own prefix "ab" in any alphabet ordering.
        Assert.equals("", AlienDictionary.foreignDictionary(new String[]{"abc", "ab"}),
                "a word listed before its own prefix is contradictory");
    }

    static void twoLetters() {
        Assert.equals("zx", AlienDictionary.foreignDictionary(new String[]{"z", "x"}), "z precedes x");
    }
}
