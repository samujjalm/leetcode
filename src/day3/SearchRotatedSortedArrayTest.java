package day3;

import testutil.Assert;

public class SearchRotatedSortedArrayTest {
    public static void main(String[] args) {
        targetFound();
        targetAbsent();
        System.out.println("SearchRotatedSortedArrayTest: all assertions passed");
    }

    static void targetFound() {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        Assert.equals(4, SearchRotatedSortedArray.search(nums, 0), "0 is at index 4");
    }

    static void targetAbsent() {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        Assert.equals(-1, SearchRotatedSortedArray.search(nums, 3), "3 is not present");
    }
}
