package day8;

public class InterleavingString {
    public static boolean isInterleave(String s1, String s2, String s3) {
        // Lengths must add up, otherwise no interleaving can exist.
        if (s1.length() + s2.length() != s3.length()) {
            return false;
        }

        // dp[i][j] = can s1[i..] and s2[j..] interleave to form s3[i+j..]?
        // The key trick: the position in s3 is FORCED to be i + j, so a 2-D table
        // over (i, j) is enough — no third dimension is needed.
        boolean[][] dp = new boolean[s1.length() + 1][s2.length() + 1];
        dp[s1.length()][s2.length()] = true; // all three exhausted together

        for (int i = s1.length(); i >= 0; i--) {
            for (int j = s2.length(); j >= 0; j--) {
                // Take the next character from s1, if it matches.
                if (i < s1.length() && s1.charAt(i) == s3.charAt(i + j) && dp[i + 1][j]) {
                    dp[i][j] = true;
                }
                // Or take it from s2. Either route succeeding is enough.
                if (j < s2.length() && s2.charAt(j) == s3.charAt(i + j) && dp[i][j + 1]) {
                    dp[i][j] = true;
                }
            }
        }
        return dp[0][0];
    }
}
