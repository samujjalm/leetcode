package day1;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class ThreeSumTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("ThreeSumTest: all assertions passed");
    }

    static void basicCase() {
        int[] input = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(-1, -1, 2),
                Arrays.asList(-1, 0, 1)
        );
        Assert.unorderedEquals(expected, ThreeSum.threeSum(input), "triplets summing to zero");
    }
}
