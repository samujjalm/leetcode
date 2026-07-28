package day10;

public class ReverseBits {
    public static int reverseBits(int n) {
        int result = 0;
        // Exactly 32 iterations, not "while n != 0": leading zeros of the input are
        // trailing zeros of the output and still have to be shifted through.
        for (int i = 0; i < 32; i++) {
            result <<= 1;
            // >>> is the unsigned shift. With >> a negative n would sign-extend and
            // feed in 1s forever, corrupting the high bits.
            result |= (n >>> i) & 1;
        }
        return result;
    }
}
