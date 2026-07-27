package day7;

public class HouseRobberII {
    public static int rob(int[] nums) {
        if (nums.length == 1) {
            return nums[0]; // with one house the circle degenerates — no neighbours to clash with
        }
        // Houses form a circle, so the first and last are adjacent and can't both be
        // robbed. Splitting into two straight-line runs — one excluding the last house,
        // one excluding the first — covers every legal choice, and the better wins.
        return Math.max(robRange(nums, 0, nums.length - 2),
                        robRange(nums, 1, nums.length - 1));
    }

    private static int robRange(int[] nums, int start, int end) {
        int twoBack = 0;
        int oneBack = 0;
        for (int i = start; i <= end; i++) {
            int current = Math.max(oneBack, twoBack + nums[i]);
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }
}
