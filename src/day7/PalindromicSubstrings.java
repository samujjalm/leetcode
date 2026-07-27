package day7;

public class PalindromicSubstrings {
    public static int countSubstrings(String s) {
        int count = 0;
        // Same expand-around-centre idea as Longest Palindromic Substring, but every
        // successful expansion IS another palindrome, so they are counted rather than
        // measured.
        for (int i = 0; i < s.length(); i++) {
            count += countFrom(s, i, i);     // odd-length centres
            count += countFrom(s, i, i + 1); // even-length centres
        }
        return count;
    }

    private static int countFrom(String s, int left, int right) {
        int found = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            found++;
            left--;
            right++;
        }
        return found;
    }
}
