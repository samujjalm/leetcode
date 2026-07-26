package day5;

import java.util.Collections;
import java.util.PriorityQueue;

public class FindMedianDataStream {
    // Two heaps split the data at the median: `small` holds the lower half with the
    // largest of them on top, `large` holds the upper half with the smallest on top.
    // The median is then always one or two peeks away — never a sort or a scan.
    private final PriorityQueue<Integer> small = new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Integer> large = new PriorityQueue<>();

    public void addNum(int num) {
        small.offer(num);
        // Enforce the ordering invariant: everything in `small` must be <= everything in `large`.
        large.offer(small.poll());
        // Keep sizes balanced, allowing `small` to hold at most one extra element.
        if (large.size() > small.size()) {
            small.offer(large.poll());
        }
    }

    public double findMedian() {
        if (small.size() > large.size()) {
            return small.peek();
        }
        return (small.peek() + large.peek()) / 2.0;
    }
}
