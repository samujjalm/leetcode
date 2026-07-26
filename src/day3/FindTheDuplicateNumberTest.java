package day3;

import testutil.Assert;

public class FindTheDuplicateNumberTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("FindTheDuplicateNumberTest: all assertions passed");
    }

    static void basicCase() {
        Assert.equals(2, FindTheDuplicateNumber.findDuplicate(new int[]{1, 3, 4, 2, 2}), "2 appears twice");
    }
}
