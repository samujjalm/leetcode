package day10;

public class MissingNumber {
    public static int missingNumber(int[] nums) {
        // XOR every index 0..n together with every value. Each number present cancels
        // against its own index, leaving only the index that has no matching value.
        // Unlike the sum formula n*(n+1)/2 - total, this cannot overflow.
        int result = nums.length; // include n itself, which has no index
        for (int i = 0; i < nums.length; i++) {
            result ^= i ^ nums[i];
        }
        return result;
    }
}
