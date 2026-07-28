package day10;

public class ReverseInteger {
    public static int reverse(int x) {
        int result = 0;
        while (x != 0) {
            int digit = x % 10; // keeps the sign in Java, so negatives need no special case
            x /= 10;

            // Check for overflow BEFORE it happens — once an int overflows the
            // evidence is gone. Java's % and / truncate toward zero, so this same
            // pair of bounds checks covers positive and negative alike.
            if (result > Integer.MAX_VALUE / 10
                    || (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }
            if (result < Integer.MIN_VALUE / 10
                    || (result == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }
            result = result * 10 + digit;
        }
        return result;
    }
}
