package day1;

import testutil.Assert;

public class TopKFrequentTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("TopKFrequentTest: all assertions passed");
    }

    static void basicCase() {
        int[] result = TopKFrequent.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2);
        // Heap tie-breaking doesn't guarantee output order, so compare as sets.
        Assert.unorderedArrayEquals(new int[]{1, 2}, result, "the two most frequent elements");
    }
}
