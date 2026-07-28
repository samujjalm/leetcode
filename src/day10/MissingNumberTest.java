package day10;

import testutil.Assert;

public class MissingNumberTest {
    public static void main(String[] args) {
        middleMissing();
        endMissing();
        singleElement();
        System.out.println("MissingNumberTest: all assertions passed");
    }

    static void middleMissing() {
        Assert.equals(2, MissingNumber.missingNumber(new int[]{3, 0, 1}), "2 is absent from 0..3");
    }

    static void endMissing() {
        // n itself is missing, which is why `result` is seeded with nums.length.
        Assert.equals(2, MissingNumber.missingNumber(new int[]{0, 1}), "the largest value is the one missing");
    }

    static void singleElement() {
        Assert.equals(1, MissingNumber.missingNumber(new int[]{0}), "range is 0..1, so 1 is missing");
    }
}
