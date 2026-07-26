package day6;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class PalindromePartitioningTest {
    public static void main(String[] args) {
        basicCase();
        singleCharacter();
        System.out.println("PalindromePartitioningTest: all assertions passed");
    }

    static void basicCase() {
        List<List<String>> expected = Arrays.asList(
                Arrays.asList("a", "a", "b"),
                Arrays.asList("aa", "b")
        );
        Assert.equals(expected, PalindromePartitioning.partition("aab"), "both palindromic partitions of \"aab\"");
    }

    static void singleCharacter() {
        // Any single character is a palindrome, so there is exactly one partition.
        Assert.equals(Arrays.asList(Arrays.asList("a")), PalindromePartitioning.partition("a"), "one-character string");
    }
}
