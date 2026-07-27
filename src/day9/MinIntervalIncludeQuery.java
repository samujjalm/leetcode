package day9;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class MinIntervalIncludeQuery {
    public static int[] minInterval(int[][] intervals, int[] queries) {
        // Process queries in increasing order so intervals can be added once, in
        // start order, and never revisited. The original positions are remembered
        // so answers can be written back where they belong.
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < queries.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(queries[a], queries[b]));
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Min-heap by interval SIZE, so the smallest covering interval is on top.
        PriorityQueue<int[]> heap = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[1] - a[0], b[1] - b[0]));

        int[] result = new int[queries.length];
        Arrays.fill(result, -1);
        int i = 0;

        for (int qi : order) {
            int q = queries[qi];
            // Admit every interval that has started by now.
            while (i < intervals.length && intervals[i][0] <= q) {
                heap.offer(intervals[i++]);
            }
            // Discard those that have already ended — they can't cover this or any
            // later (larger) query, so removing them is permanent.
            while (!heap.isEmpty() && heap.peek()[1] < q) {
                heap.poll();
            }
            if (!heap.isEmpty()) {
                result[qi] = heap.peek()[1] - heap.peek()[0] + 1;
            }
        }
        return result;
    }
}
