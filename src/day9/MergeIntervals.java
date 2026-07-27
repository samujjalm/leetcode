package day9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    public static int[][] merge(int[][] intervals) {
        if (intervals.length == 0) {
            return new int[0][];
        }
        // Sorting by start is what makes a single pass sufficient: any interval that
        // overlaps the current block must begin before that block ends, so only the
        // most recent block ever needs checking.
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] current = new int[]{intervals[0][0], intervals[0][1]};
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= current[1]) {
                // Overlap: extend. Math.max matters because the next interval can be
                // fully contained inside the current one.
                current[1] = Math.max(current[1], intervals[i][1]);
            } else {
                merged.add(current);
                current = new int[]{intervals[i][0], intervals[i][1]};
            }
        }
        merged.add(current);
        return merged.toArray(new int[merged.size()][]);
    }
}
