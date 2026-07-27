package day9;

public class RegularExpressionMatching {
    public static boolean isMatch(String s, String p) {
        // dp[i][j] = does s[i..] match p[j..]?
        // Filled bottom-right to top-left so both smaller subproblems are ready.
        boolean[][] dp = new boolean[s.length() + 1][p.length() + 1];
        dp[s.length()][p.length()] = true; // both exhausted together

        for (int i = s.length(); i >= 0; i--) {
            for (int j = p.length() - 1; j >= 0; j--) {
                boolean firstMatches = i < s.length()
                        && (p.charAt(j) == s.charAt(i) || p.charAt(j) == '.');

                // A '*' always belongs to the character BEFORE it, so peek ahead.
                if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
                    // Two independent choices:
                    //   skip the whole "x*" group (zero occurrences), or
                    //   consume one char of s and stay on the same pattern position
                    //   (which is what allows many occurrences).
                    dp[i][j] = dp[i][j + 2] || (firstMatches && dp[i + 1][j]);
                } else {
                    dp[i][j] = firstMatches && dp[i + 1][j + 1];
                }
            }
        }
        return dp[0][0];
    }
}
