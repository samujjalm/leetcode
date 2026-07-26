package day2;

import testutil.Assert;

public class BinarySearchTest {
    public static void main(String[] args) {
        found();
        notFound();
        System.out.println("BinarySearchTest: all assertions passed");
    }

    static void found() {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        Assert.equals(4, BinarySearch.search(nums, 9), "9 is at index 4");
    }

    static void notFound() {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        Assert.equals(-1, BinarySearch.search(nums, 2), "2 is not present");
    }
}
