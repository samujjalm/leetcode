package day5;

import testutil.Assert;

public class KthLargestInArrayTest {
    public static void main(String[] args) {
        basicCase();
        duplicatesCountSeparately();
        kEqualsOne();
        System.out.println("KthLargestInArrayTest: all assertions passed");
    }

    static void basicCase() {
        Assert.equals(5, KthLargestInArray.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2), "2nd largest is 5");
    }

    static void duplicatesCountSeparately() {
        // "k-th largest" counts positions, not distinct values, so duplicates
        // each occupy their own rank.
        Assert.equals(4, KthLargestInArray.findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4), "4th largest counting duplicates");
    }

    static void kEqualsOne() {
        Assert.equals(6, KthLargestInArray.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 1), "k=1 is the maximum");
    }
}
