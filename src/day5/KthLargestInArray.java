package day5;

import java.util.PriorityQueue;

public class KthLargestInArray {
    public static int findKthLargest(int[] nums, int k) {
        // Min-heap holding only the k largest values seen so far; its root is
        // therefore the k-th largest. Capping at k keeps each operation O(log k).
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }
}
