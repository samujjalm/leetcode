package day9;

import java.util.ArrayList;
import java.util.List;

public class PartitionLabels {
    public static List<Integer> partitionLabels(String s) {
        // A partition can only close once every letter inside it has had its LAST
        // occurrence. So precompute the final index of each letter.
        int[] lastIndex = new int[26];
        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }

        List<Integer> sizes = new ArrayList<>();
        int start = 0;
        int end = 0;
        for (int i = 0; i < s.length(); i++) {
            // Every letter seen stretches the partition to at least its last occurrence.
            end = Math.max(end, lastIndex[s.charAt(i) - 'a']);
            // Reaching that boundary means nothing inside recurs later — close here.
            if (i == end) {
                sizes.add(end - start + 1);
                start = i + 1;
            }
        }
        return sizes;
    }
}
