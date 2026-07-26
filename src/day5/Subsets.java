package day5;

import java.util.ArrayList;
import java.util.List;

public class Subsets {
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    // Every index is a binary choice: include nums[i] or don't. Recording the
    // current path at every node of that decision tree (not just at the leaves)
    // is what collects all 2^n subsets.
    private static void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));
        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrack(nums, i + 1, current, result);
            // Undo the choice so the next iteration explores a sibling branch.
            current.remove(current.size() - 1);
        }
    }
}
