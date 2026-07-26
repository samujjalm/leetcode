package testutil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Assert {
    private Assert() {}

    public static void equals(Object expected, Object actual, String msg) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(msg + " -- expected: " + expected + ", actual: " + actual);
        }
    }

    public static void arrayEquals(int[] expected, int[] actual, String msg) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(msg + " -- expected: " + Arrays.toString(expected)
                    + ", actual: " + Arrays.toString(actual));
        }
    }

    public static void arrayEquals(char[] expected, char[] actual, String msg) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(msg + " -- expected: " + Arrays.toString(expected)
                    + ", actual: " + Arrays.toString(actual));
        }
    }

    public static void deepEquals(int[][] expected, int[][] actual, String msg) {
        if (!Arrays.deepEquals(expected, actual)) {
            throw new AssertionError(msg + " -- expected: " + Arrays.deepToString(expected)
                    + ", actual: " + Arrays.deepToString(actual));
        }
    }

    public static void deepEquals(char[][] expected, char[][] actual, String msg) {
        if (!Arrays.deepEquals(expected, actual)) {
            throw new AssertionError(msg + " -- expected: " + Arrays.deepToString(expected)
                    + ", actual: " + Arrays.deepToString(actual));
        }
    }

    // Some results (unsorted int arrays like TopKFrequent's) are correct regardless of order.
    public static void unorderedArrayEquals(int[] expected, int[] actual, String msg) {
        int[] a = expected.clone();
        int[] b = actual.clone();
        Arrays.sort(a);
        Arrays.sort(b);
        if (!Arrays.equals(a, b)) {
            throw new AssertionError(msg + " -- expected(sorted): " + Arrays.toString(a)
                    + ", actual(sorted): " + Arrays.toString(b));
        }
    }

    // Nested-list results (groupAnagrams, threeSum, subsets, permutations...) whose outer
    // and inner order is unspecified by the problem.
    public static void unorderedEquals(List<List<Integer>> expected, List<List<Integer>> actual, String msg) {
        List<List<Integer>> a = normalize(expected);
        List<List<Integer>> b = normalize(actual);
        if (!a.equals(b)) {
            throw new AssertionError(msg + " -- expected(sorted): " + a + ", actual(sorted): " + b);
        }
    }

    public static void unorderedStringListsEquals(List<List<String>> expected, List<List<String>> actual, String msg) {
        List<List<String>> a = normalizeStrings(expected);
        List<List<String>> b = normalizeStrings(actual);
        if (!a.equals(b)) {
            throw new AssertionError(msg + " -- expected(sorted): " + a + ", actual(sorted): " + b);
        }
    }

    private static List<List<Integer>> normalize(List<List<Integer>> in) {
        List<List<Integer>> copy = new ArrayList<>();
        for (List<Integer> inner : in) {
            List<Integer> s = new ArrayList<>(inner);
            Collections.sort(s);
            copy.add(s);
        }
        copy.sort((x, y) -> x.toString().compareTo(y.toString()));
        return copy;
    }

    private static List<List<String>> normalizeStrings(List<List<String>> in) {
        List<List<String>> copy = new ArrayList<>();
        for (List<String> inner : in) {
            List<String> s = new ArrayList<>(inner);
            Collections.sort(s);
            copy.add(s);
        }
        copy.sort((x, y) -> x.toString().compareTo(y.toString()));
        return copy;
    }

    public static void isTrue(boolean condition, String msg) {
        if (!condition) throw new AssertionError(msg);
    }

    public static void isFalse(boolean condition, String msg) {
        if (condition) throw new AssertionError(msg);
    }
}
