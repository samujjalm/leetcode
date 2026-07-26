package day3;

import testutil.Assert;

public class FindMinRotatedSortedArrayTest {
    public static void main(String[] args) {
        rotatedInMiddle();
        rotatedNearEnd();
        System.out.println("FindMinRotatedSortedArrayTest: all assertions passed");
    }

    static void rotatedInMiddle() {
        Assert.equals(1, FindMinRotatedSortedArray.findMin(new int[]{3, 4, 5, 1, 2}), "rotation point at index 3");
    }

    static void rotatedNearEnd() {
        Assert.equals(0, FindMinRotatedSortedArray.findMin(new int[]{4, 5, 6, 7, 0, 1, 2}), "rotation point at index 4");
    }
}
