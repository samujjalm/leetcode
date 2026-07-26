package day5;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class PermutationsTest {
    public static void main(String[] args) {
        basicCase();
        singleElement();
        System.out.println("PermutationsTest: all assertions passed");
    }

    static void basicCase() {
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(1, 3, 2),
                Arrays.asList(2, 1, 3),
                Arrays.asList(2, 3, 1),
                Arrays.asList(3, 1, 2),
                Arrays.asList(3, 2, 1)
        );
        Assert.equals(expected, Permutations.permute(new int[]{1, 2, 3}), "all 3! = 6 orderings");
    }

    static void singleElement() {
        Assert.equals(Arrays.asList(Arrays.asList(7)), Permutations.permute(new int[]{7}), "one element has exactly one permutation");
    }
}
