package day10;

public class CountingBits {
    public static int[] countBits(int n) {
        int[] result = new int[n + 1];
        // i >> 1 drops i's lowest bit, and that shifted value is always smaller than
        // i, so its answer is already computed. Add back the bit that was dropped:
        //   bits(i) = bits(i / 2) + (lowest bit of i)
        // This is DP over the bit representation rather than counting each number.
        for (int i = 1; i <= n; i++) {
            result[i] = result[i >> 1] + (i & 1);
        }
        return result;
    }
}
