package day10;

public class SumOfTwoIntegers {
    public static int getSum(int a, int b) {
        // Addition rebuilt from bit logic, with + and - forbidden:
        //   a ^ b  gives the sum ignoring carries
        //   a & b  marks positions that generate a carry, shifted left one place
        // Feed the carry back in until nothing carries. This works unchanged for
        // negatives because two's complement makes the same bit rules apply.
        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry;
        }
        return a;
    }
}
