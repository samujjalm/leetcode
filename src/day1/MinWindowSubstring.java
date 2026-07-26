package day1;

public class MinWindowSubstring {
    public String minWindow(String s, String t) {
        if (s.length() < t.length() || t.isEmpty()) {
            return "";
        }

        // need[c] = how many of character c the window still requires.
        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++;
        }
        int required = t.length(); // total characters still missing from the window

        int left = 0;
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // If this char was still needed (count > 0), consuming it reduces the deficit.
            if (need[c] > 0) {
                required--;
            }
            need[c]--; // may go negative for surplus characters

            // Once required == 0 the window covers all of t → try to shrink from the left.
            while (required == 0) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                char leftChar = s.charAt(left);
                need[leftChar]++;
                // If removing it pushes need above 0, the window is now missing a char.
                if (need[leftChar] > 0) {
                    required++;
                }
                left++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}
