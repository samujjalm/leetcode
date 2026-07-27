package day9;

public class JumpGameII {
    public static int jump(int[] nums) {
        // BFS by "levels": every jump opens a window of reachable indices.
        // [left, right] is the current level; farthest is the union of everything
        // reachable from it, which becomes the next level. Counting levels counts jumps.
        int jumps = 0;
        int left = 0;
        int right = 0;

        while (right < nums.length - 1) {
            int farthest = 0;
            for (int i = left; i <= right; i++) {
                farthest = Math.max(farthest, i + nums[i]);
            }
            left = right + 1;
            right = farthest;
            jumps++;
        }
        return jumps;
    }
}
