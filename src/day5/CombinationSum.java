package day5;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, 0, target, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] candidates, int start, int remaining,
                                  List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (remaining < 0) {
            return; // overshot the target — abandon this branch
        }
        for (int i = start; i < candidates.length; i++) {
            current.add(candidates[i]);
            // Pass i, not i + 1: the same candidate may be reused any number of
            // times. Never going backwards is what prevents permutations of the
            // same multiset from being reported as separate combinations.
            backtrack(candidates, i, remaining - candidates[i], current, result);
            current.remove(current.size() - 1);
        }
    }
}
