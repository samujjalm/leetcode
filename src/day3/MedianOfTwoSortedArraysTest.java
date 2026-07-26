package day3;

import testutil.Assert;

public class MedianOfTwoSortedArraysTest {
    public static void main(String[] args) {
        oddTotalLength();
        evenTotalLength();
        System.out.println("MedianOfTwoSortedArraysTest: all assertions passed");
    }

    static void oddTotalLength() {
        Assert.equals(2.0, MedianOfTwoSortedArrays.findMedianSortedArrays(new int[]{1, 3}, new int[]{2}), "merged [1,2,3], median 2");
    }

    static void evenTotalLength() {
        Assert.equals(2.5, MedianOfTwoSortedArrays.findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}), "merged [1,2,3,4], median 2.5");
    }
}
