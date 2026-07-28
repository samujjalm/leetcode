package day10;

import testutil.Assert;

public class PlusOneTest {
    public static void main(String[] args) {
        noCarry();
        allNines();
        partialCarry();
        System.out.println("PlusOneTest: all assertions passed");
    }

    static void noCarry() {
        Assert.arrayEquals(new int[]{1, 2, 4}, PlusOne.plusOne(new int[]{1, 2, 3}), "early return, no carry");
    }

    static void allNines() {
        // The only case where the array must grow.
        Assert.arrayEquals(new int[]{1, 0}, PlusOne.plusOne(new int[]{9}), "9 becomes 10");
        Assert.arrayEquals(new int[]{1, 0, 0, 0}, PlusOne.plusOne(new int[]{9, 9, 9}), "999 becomes 1000");
    }

    static void partialCarry() {
        Assert.arrayEquals(new int[]{2, 0, 0}, PlusOne.plusOne(new int[]{1, 9, 9}), "199 becomes 200, same length");
    }
}
