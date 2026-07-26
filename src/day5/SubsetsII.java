package day5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsetsII {
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        // Sorting groups equal values together so duplicates can be skipped by
        // comparing against the immediately preceding element.
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));
        for (int i = start; i < nums.length; i++) {
            // Only the FIRST occurrence of a value gets to branch at this depth;
            // later copies would generate subsets already produced. Note the
            // i > start guard (not i > 0) — a duplicate is still allowed to be
            // picked up deeper in the same path, just not as a sibling choice.
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            current.add(nums[i]);
            backtrack(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}
