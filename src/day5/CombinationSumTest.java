package day5;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class CombinationSumTest {
    public static void main(String[] args) {
        basicCase();
        noCombinationPossible();
        System.out.println("CombinationSumTest: all assertions passed");
    }

    static void basicCase() {
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(2, 2, 3),
                Arrays.asList(7)
        );
        Assert.equals(expected, CombinationSum.combinationSum(new int[]{2, 3, 6, 7}, 7),
                "2+2+3 and 7 — note 2 is reused, and [3,2,2] is not reported separately");
    }

    static void noCombinationPossible() {
        List<List<Integer>> result = CombinationSum.combinationSum(new int[]{3, 5}, 4);
        Assert.isTrue(result.isEmpty(), "no subset of {3,5} sums to 4");
    }
}
