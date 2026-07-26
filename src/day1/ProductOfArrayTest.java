package day1;

import testutil.Assert;

public class ProductOfArrayTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("ProductOfArrayTest: all assertions passed");
    }

    static void basicCase() {
        int[] result = new ProductOfArray().productExceptSelf(new int[]{1, 2, 3, 4});
        Assert.arrayEquals(new int[]{24, 12, 8, 6}, result, "product of all others");
    }
}
