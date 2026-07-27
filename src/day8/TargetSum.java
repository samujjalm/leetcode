package day8;

import java.util.HashMap;
import java.util.Map;

public class TargetSum {
    public static int findTargetSumWays(int[] nums, int target) {
        return count(nums, 0, 0, target, new HashMap<>());
    }

    // Memo key is (index, runningSum): two different sign choices that reach the same
    // sum at the same index have identical futures, so the work is shared.
    private static int count(int[] nums, int index, int sum, int target, Map<String, Integer> memo) {
        if (index == nums.length) {
            return sum == target ? 1 : 0;
        }
        String key = index + "," + sum;
        Integer cached = memo.get(key);
        if (cached != null) {
            return cached;
        }
        // Each number is either added or subtracted — two branches, no skipping.
        int ways = count(nums, index + 1, sum + nums[index], target, memo)
                 + count(nums, index + 1, sum - nums[index], target, memo);
        memo.put(key, ways);
        return ways;
    }
}
