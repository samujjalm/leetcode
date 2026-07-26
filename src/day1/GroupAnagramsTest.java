package day1;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class GroupAnagramsTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("GroupAnagramsTest: all assertions passed");
    }

    static void basicCase() {
        String[] input = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> expected = Arrays.asList(
                Arrays.asList("bat"),
                Arrays.asList("nat", "tan"),
                Arrays.asList("ate", "eat", "tea")
        );
        Assert.unorderedStringListsEquals(expected, GroupAnagrams.groupAnagrams(input), "groups of anagrams");
    }
}
