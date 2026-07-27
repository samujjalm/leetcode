package day7;

public class LongestPalindromicSubstring {
    public static String longestPalindrome(String s) {
        int bestStart = 0;
        int bestLength = 0;

        // Every palindrome has a centre, and there are only 2n-1 of them: n single
        // characters (odd length) and n-1 gaps between characters (even length).
        // Expanding outward from each centre is O(n^2) with no table required.
        for (int i = 0; i < s.length(); i++) {
            int oddLen = expand(s, i, i);
            int evenLen = expand(s, i, i + 1);
            int len = Math.max(oddLen, evenLen);
            if (len > bestLength) {
                bestLength = len;
                // Recover the start from the centre and the length.
                bestStart = i - (len - 1) / 2;
            }
        }
        return s.substring(bestStart, bestStart + bestLength);
    }

    private static int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // The loop overshoots by one on each side, hence -1 rather than +1.
        return right - left - 1;
    }
}
