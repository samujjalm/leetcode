package day8;

public class EditDistance {
    public static int minDistance(String word1, String word2) {
        // dp[i][j] = edits needed to turn word1[i..] into word2[j..].
        int[][] dp = new int[word1.length() + 1][word2.length() + 1];

        // Base cases: whatever remains must be deleted, or inserted, one char at a time.
        for (int i = 0; i <= word1.length(); i++) {
            dp[i][word2.length()] = word1.length() - i; // delete the rest of word1
        }
        for (int j = 0; j <= word2.length(); j++) {
            dp[word1.length()][j] = word2.length() - j; // insert the rest of word2
        }

        for (int i = word1.length() - 1; i >= 0; i--) {
            for (int j = word2.length() - 1; j >= 0; j--) {
                if (word1.charAt(i) == word2.charAt(j)) {
                    dp[i][j] = dp[i + 1][j + 1]; // characters agree — no edit needed
                } else {
                    // The three edit operations, each costing 1:
                    //   delete  -> skip a char of word1
                    //   insert  -> skip a char of word2
                    //   replace -> skip both
                    dp[i][j] = 1 + Math.min(dp[i + 1][j],
                                   Math.min(dp[i][j + 1], dp[i + 1][j + 1]));
                }
            }
        }
        return dp[0][0];
    }
}
