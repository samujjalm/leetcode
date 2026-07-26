package day5;

import testutil.Assert;

public class KthLargestInStreamTest {
    public static void main(String[] args) {
        basicSequence();
        fewerThanKInitialValues();
        System.out.println("KthLargestInStreamTest: all assertions passed");
    }

    static void basicSequence() {
        KthLargestInStream stream = new KthLargestInStream(3, new int[]{4, 5, 8, 2});
        Assert.equals(4, stream.add(3), "3rd largest of [4,5,8,2,3]");
        Assert.equals(5, stream.add(5), "3rd largest of [4,5,8,2,3,5]");
        Assert.equals(5, stream.add(10), "3rd largest after adding 10");
        Assert.equals(8, stream.add(9), "3rd largest after adding 9");
        Assert.equals(8, stream.add(4), "3rd largest is unchanged by a small value");
    }

    static void fewerThanKInitialValues() {
        // The heap isn't full yet, so its root is simply the smallest so far.
        KthLargestInStream stream = new KthLargestInStream(2, new int[]{});
        Assert.equals(5, stream.add(5), "only one value present");
        Assert.equals(5, stream.add(9), "2nd largest of [5,9]");
    }
}
