package day10;

public class NumberOf1Bits {
    public static int hammingWeight(int n) {
        int count = 0;
        // n & (n - 1) clears exactly the lowest set bit, so this loops once per
        // 1-bit rather than once per bit position — much better on sparse inputs.
        // It also sidesteps the sign problem: shifting a negative int right would
        // sign-extend and never terminate.
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }
}
