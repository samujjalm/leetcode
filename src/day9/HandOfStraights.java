package day9;

import java.util.Map;
import java.util.TreeMap;

public class HandOfStraights {
    public static boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false; // cards can't divide evenly into groups
        }

        // TreeMap keeps counts sorted, so the smallest remaining card is always
        // available in O(log n) — and that card MUST start a group, since nothing
        // smaller is left to precede it.
        TreeMap<Integer, Integer> counts = new TreeMap<>();
        for (int card : hand) {
            counts.merge(card, 1, Integer::sum);
        }

        while (!counts.isEmpty()) {
            int start = counts.firstKey();
            // Consume exactly one of each consecutive card from `start`.
            for (int card = start; card < start + groupSize; card++) {
                Integer available = counts.get(card);
                if (available == null) {
                    return false; // the run is broken — no valid grouping exists
                }
                if (available == 1) {
                    counts.remove(card);
                } else {
                    counts.put(card, available - 1);
                }
            }
        }
        return true;
    }
}
