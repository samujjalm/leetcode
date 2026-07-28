package day10;

import testutil.Assert;

public class SingleNumberTest {
    public static void main(String[] args) {
        basicCases();
        singleElement();
        System.out.println("SingleNumberTest: all assertions passed");
    }

    static void basicCases() {
        Assert.equals(1, SingleNumber.singleNumber(new int[]{2, 2, 1}), "the 2s cancel");
        // XOR is order-independent, so interleaved pairs cancel just as well.
        Assert.equals(4, SingleNumber.singleNumber(new int[]{4, 1, 2, 1, 2}), "pairs need not be adjacent");
    }

    static void singleElement() {
        Assert.equals(7, SingleNumber.singleNumber(new int[]{7}), "0 XOR 7 is 7");
    }
}
