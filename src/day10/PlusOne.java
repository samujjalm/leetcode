package day10;

public class PlusOne {
    public static int[] plusOne(int[] digits) {
        // Walk from the least significant digit. Anything below 9 absorbs the carry
        // and the work is done, so most inputs return early.
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0; // a 9 becomes 0 and the carry continues left
        }
        // Falling out of the loop means every digit was 9 (e.g. 999 -> 1000), which
        // is the ONLY case needing a longer array.
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}
