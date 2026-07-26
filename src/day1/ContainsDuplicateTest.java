package day1;

import testutil.Assert;

public class ContainsDuplicateTest {
    public static void main(String[] args) {
        hasDuplicate();
        noDuplicate();
        System.out.println("ContainsDuplicateTest: all assertions passed");
    }

    static void hasDuplicate() {
        Assert.isTrue(ContainsDuplicate.containsDuplicate(new int[]{1, 2, 3, 1}), "duplicate should be found");
    }

    static void noDuplicate() {
        Assert.isFalse(ContainsDuplicate.containsDuplicate(new int[]{1, 2, 3, 4}), "no duplicate present");
    }
}
