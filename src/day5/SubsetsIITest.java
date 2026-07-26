package day5;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import testutil.Assert;

public class SubsetsIITest {
    public static void main(String[] args) {
        basicCase();
        allIdenticalValues();
        System.out.println("SubsetsIITest: all assertions passed");
    }

    static void basicCase() {
        List<List<Integer>> expected = Arrays.asList(
                Collections.emptyList(),
                Arrays.asList(1),
                Arrays.asList(1, 2),
                Arrays.asList(1, 2, 2),
                Arrays.asList(2),
                Arrays.asList(2, 2)
        );
        Assert.equals(expected, SubsetsII.subsetsWithDup(new int[]{1, 2, 2}),
                "6 unique subsets — [2] appears once, not twice");
    }

    static void allIdenticalValues() {
        // With n identical values there are only n+1 distinct subsets, one per length.
        List<List<Integer>> expected = Arrays.asList(
                Collections.emptyList(),
                Arrays.asList(3),
                Arrays.asList(3, 3),
                Arrays.asList(3, 3, 3)
        );
        Assert.equals(expected, SubsetsII.subsetsWithDup(new int[]{3, 3, 3}), "one subset per possible length");
    }
}
