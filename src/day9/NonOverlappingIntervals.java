package day9;

import java.util.Arrays;

public class NonOverlappingIntervals {
    public static int eraseOverlapIntervals(int[][] intervals) {
        // Sort by END time. The greedy insight: among conflicting intervals, keeping
        // the one that finishes earliest leaves the most room for everything after,
        // so it is never worse than any other choice.
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int kept = 0;
        int lastEnd = Integer.MIN_VALUE;
        for (int[] interval : intervals) {
            // Touching endpoints don't count as overlapping ([1,2] and [2,3] are fine).
            if (interval[0] >= lastEnd) {
                kept++;
                lastEnd = interval[1];
            }
        }
        return intervals.length - kept;
    }
}
