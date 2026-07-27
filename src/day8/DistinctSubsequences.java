package day8;

public class DistinctSubsequences {
    public static int numDistinct(String s, String t) {
        // dp[i][j] = how many distinct ways s[i..] can produce t[j..].
        int[][] dp = new int[s.length() + 1][t.length() + 1];

        // Having matched all of t is one complete way, regardless of what's left of s.
        for (int i = 0; i <= s.length(); i++) {
            dp[i][t.length()] = 1;
        }
        // Running out of s with t unfinished is zero ways (already 0 by default).

        for (int i = s.length() - 1; i >= 0; i--) {
            for (int j = t.length() - 1; j >= 0; j--) {
                // Always an option: skip s[i] entirely.
                dp[i][j] = dp[i + 1][j];
                // If the characters match, ADD the count where s[i] is consumed to
                // match t[j]. Both choices are genuinely distinct subsequences, which
                // is why this adds rather than taking a max.
                if (s.charAt(i) == t.charAt(j)) {
                    dp[i][j] += dp[i + 1][j + 1];
                }
            }
        }
        return dp[0][0];
    }
}
