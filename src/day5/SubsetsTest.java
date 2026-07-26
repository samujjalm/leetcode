package day5;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import testutil.Assert;

public class SubsetsTest {
    public static void main(String[] args) {
        basicCase();
        singleElement();
        System.out.println("SubsetsTest: all assertions passed");
    }

    static void basicCase() {
        List<List<Integer>> expected = Arrays.asList(
                Collections.emptyList(),
                Arrays.asList(1),
                Arrays.asList(1, 2),
                Arrays.asList(1, 2, 3),
                Arrays.asList(1, 3),
                Arrays.asList(2),
                Arrays.asList(2, 3),
                Arrays.asList(3)
        );
        Assert.equals(expected, Subsets.subsets(new int[]{1, 2, 3}), "all 2^3 = 8 subsets");
    }

    static void singleElement() {
        List<List<Integer>> expected = Arrays.asList(Collections.emptyList(), Arrays.asList(0));
        Assert.equals(expected, Subsets.subsets(new int[]{0}), "the empty set plus the one-element set");
    }
}
