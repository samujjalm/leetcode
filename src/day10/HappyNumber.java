package day10;

public class HappyNumber {
    public static boolean isHappy(int n) {
        // Repeatedly squaring digits is a function n -> next(n), so the sequence is
        // an implicit linked list. A non-happy number must cycle (values are bounded),
        // so Floyd's slow/fast detection settles it without storing seen values.
        int slow = n;
        int fast = next(n);
        while (fast != 1 && slow != fast) {
            slow = next(slow);
            fast = next(next(fast));
        }
        return fast == 1;
    }

    private static int next(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }
}
