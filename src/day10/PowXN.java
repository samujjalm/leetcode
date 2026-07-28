package day10;

public class PowXN {
    public static double myPow(double x, int n) {
        // Widen to long BEFORE negating: n can be Integer.MIN_VALUE, whose negation
        // overflows back to itself as an int, silently producing the wrong sign.
        long exponent = n;
        if (exponent < 0) {
            x = 1 / x;
            exponent = -exponent;
        }

        // Exponentiation by squaring: x^n = (x^(n/2))^2, halving the exponent each
        // step instead of multiplying n times.
        double result = 1;
        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result *= x; // an odd exponent leaves one factor behind
            }
            x *= x;
            exponent >>= 1;
        }
        return result;
    }
}
