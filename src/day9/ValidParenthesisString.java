package day9;

public class ValidParenthesisString {
    public static boolean checkValidString(String s) {
        // Track the RANGE of possible open-paren counts rather than one number,
        // because each '*' can be '(', ')' or empty. low assumes every '*' is ')',
        // high assumes every '*' is '('.
        int low = 0;
        int high = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                low++;
                high++;
            } else if (c == ')') {
                low--;
                high--;
            } else { // '*'
                low--;  // treat as ')'
                high++; // treat as '('
            }
            // high < 0 means even the most generous reading has too many ')'.
            if (high < 0) {
                return false;
            }
            // low is allowed to go negative in principle, but clamp it: a negative
            // count is not a real state, and letting it drift would wrongly permit
            // strings later on.
            low = Math.max(low, 0);
        }
        // Valid only if zero open parens is achievable.
        return low == 0;
    }
}
