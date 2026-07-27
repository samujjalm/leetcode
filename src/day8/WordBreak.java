package day8;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordBreak {
    public static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> words = new HashSet<>(wordDict);
        // dp[i] = can s[0..i) be segmented entirely into dictionary words?
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true; // the empty prefix is trivially segmentable

        for (int end = 1; end <= s.length(); end++) {
            for (int start = 0; start < end; start++) {
                // Split at `start`: the left part must already be segmentable and the
                // right part must be a single dictionary word.
                if (dp[start] && words.contains(s.substring(start, end))) {
                    dp[end] = true;
                    break; // one valid split is enough
                }
            }
        }
        return dp[s.length()];
    }
}
