package day7;

public class DecodeWays {
    public static int numDecodings(String s) {
        if (s.isEmpty() || s.charAt(0) == '0') {
            return 0; // a leading zero can never start a valid letter
        }

        // ways(i) = ways(i-1) if s[i] is a valid single digit,
        //         + ways(i-2) if s[i-1..i] is a valid pair (10..26).
        // Same two-term recurrence as Climbing Stairs, but each step is conditional.
        int twoBack = 1; // empty prefix
        int oneBack = 1; // first character, already checked non-zero

        for (int i = 1; i < s.length(); i++) {
            int current = 0;
            if (s.charAt(i) != '0') {
                current += oneBack; // stands alone as 1-9
            }
            int pair = (s.charAt(i - 1) - '0') * 10 + (s.charAt(i) - '0');
            if (pair >= 10 && pair <= 26) {
                current += twoBack; // pairs with the previous digit as 10-26
            }
            // Neither option valid (e.g. "30") means the whole string is undecodable.
            if (current == 0) {
                return 0;
            }
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }
}
