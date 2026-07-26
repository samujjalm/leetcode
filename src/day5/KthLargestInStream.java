package day5;

import java.util.PriorityQueue;

public class KthLargestInStream {
    private final int k;
    private final PriorityQueue<Integer> minHeap = new PriorityQueue<>();

    public KthLargestInStream(int k, int[] nums) {
        this.k = k;
        for (int num : nums) {
            add(num);
        }
    }

    public int add(int val) {
        minHeap.offer(val);
        // Keeping only the k largest values means the smallest of them — the
        // heap's root — is by definition the k-th largest overall.
        if (minHeap.size() > k) {
            minHeap.poll();
        }
        return minHeap.peek();
    }
}
