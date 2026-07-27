package day8;

public class LongestCommonSubsequence {
    public static int longestCommonSubsequence(String text1, String text2) {
        // dp[i][j] = LCS length of text1[i..] and text2[j..]. Building from the
        // bottom-right means both smaller subproblems are already solved.
        int[][] dp = new int[text1.length() + 1][text2.length() + 1];

        for (int i = text1.length() - 1; i >= 0; i--) {
            for (int j = text2.length() - 1; j >= 0; j--) {
                if (text1.charAt(i) == text2.charAt(j)) {
                    // Characters match: consume both and add 1. No need to also try
                    // skipping — using a matching pair is never worse.
                    dp[i][j] = 1 + dp[i + 1][j + 1];
                } else {
                    // Otherwise skip one character from whichever side does better.
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j + 1]);
                }
            }
        }
        return dp[0][0];
    }
}
