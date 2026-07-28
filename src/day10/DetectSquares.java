package day10;

import java.util.HashMap;
import java.util.Map;

public class DetectSquares {
    // Points can repeat, and a duplicate point genuinely multiplies the square count,
    // so counts are needed rather than a set.
    private final Map<Long, Integer> counts = new HashMap<>();

    public void add(int[] point) {
        counts.merge(key(point[0], point[1]), 1, Integer::sum);
    }

    public int count(int[] point) {
        int qx = point[0], qy = point[1];
        int total = 0;
        // Iterate candidate DIAGONAL partners. Fixing the query and its diagonal
        // opposite determines the whole axis-aligned square, so the other two
        // corners are just looked up rather than searched for.
        for (Map.Entry<Long, Integer> entry : counts.entrySet()) {
            int px = (int) (entry.getKey() >> 32);
            int py = (int) (entry.getKey() & 0xffffffffL);
            // Must be a true diagonal: equal side lengths and not sharing an axis.
            if (Math.abs(px - qx) != Math.abs(py - qy) || px == qx || py == qy) {
                continue;
            }
            // The counts multiply because each distinct copy forms its own square.
            total += entry.getValue()
                    * counts.getOrDefault(key(px, qy), 0)
                    * counts.getOrDefault(key(qx, py), 0);
        }
        return total;
    }

    // Pack two ints into one long so coordinates key a single map without string building.
    private static long key(int x, int y) {
        return ((long) x << 32) | (y & 0xffffffffL);
    }
}
