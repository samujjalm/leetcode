package day5;

import java.util.PriorityQueue;

public class KClosestPoints {
    public static int[][] kClosest(int[][] points, int k) {
        // Max-heap by squared distance, capped at size k: the farthest of the
        // current best k sits on top and is evicted as soon as a closer one arrives.
        // Comparing squared distances avoids a needless sqrt — it preserves ordering.
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
                (a, b) -> dist(b) - dist(a));

        for (int[] point : points) {
            maxHeap.offer(point);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            result[i] = maxHeap.poll();
        }
        return result;
    }

    private static int dist(int[] point) {
        return point[0] * point[0] + point[1] * point[1];
    }
}
