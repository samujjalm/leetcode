package day10;

public class SingleNumber {
    public static int singleNumber(int[] nums) {
        // XOR is its own inverse (a ^ a == 0) and order-independent, so every value
        // appearing twice cancels itself out and only the lone value survives.
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }
}
