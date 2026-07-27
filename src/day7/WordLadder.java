package day7;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class WordLadder {
    public static int ladderLength(String beginWord, String endWord, java.util.List<String> wordList) {
        Set<String> unused = new HashSet<>(wordList);
        if (!unused.contains(endWord)) {
            return 0; // the target must itself be a legal word
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        unused.remove(beginWord);
        int length = 1; // the sequence counts words, not steps, so beginWord is word 1

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                String word = queue.poll();
                if (word.equals(endWord)) {
                    return length;
                }
                // Generate every one-letter mutation rather than comparing against
                // every dictionary word: 26*L candidates beats scanning N words when
                // the dictionary is large.
                char[] chars = word.toCharArray();
                for (int pos = 0; pos < chars.length; pos++) {
                    char original = chars[pos];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[pos] = c;
                        String candidate = new String(chars);
                        // Removing on enqueue (not on dequeue) keeps a word from being
                        // queued twice by two different neighbours at the same level.
                        if (unused.remove(candidate)) {
                            queue.offer(candidate);
                        }
                    }
                    chars[pos] = original;
                }
            }
            length++;
        }
        return 0;
    }
}
