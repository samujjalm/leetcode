package day5;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class CombinationSumIITest {
    public static void main(String[] args) {
        basicCase();
        duplicateValuesUsedTwiceLegitimately();
        System.out.println("CombinationSumIITest: all assertions passed");
    }

    static void basicCase() {
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(1, 1, 6),
                Arrays.asList(1, 2, 5),
                Arrays.asList(1, 7),
                Arrays.asList(2, 6)
        );
        Assert.equals(expected, CombinationSumII.combinationSum2(new int[]{10, 1, 2, 7, 6, 1, 5}, 8),
                "four combinations, no duplicates among them");
    }

    static void duplicateValuesUsedTwiceLegitimately() {
        // [1,1,6] above proves the point: two DIFFERENT 1s may both be used, since
        // the skip rule only blocks duplicates at the same decision depth, not
        // deeper in the same path.
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(1, 2, 2),
                Arrays.asList(5)
        );
        Assert.equals(expected, CombinationSumII.combinationSum2(new int[]{2, 5, 2, 1, 2}, 5),
                "both copies of 2 are usable in one combination");
    }
}
