package day7;

public class ClimbingStairs {
    public static int climbStairs(int n) {
        // To reach step n you must have come from n-1 (one step) or n-2 (two steps),
        // so ways(n) = ways(n-1) + ways(n-2) — the Fibonacci recurrence.
        // Only the last two values matter, so no array is needed.
        int twoBack = 1; // ways to reach step 0 (do nothing)
        int oneBack = 1; // ways to reach step 1
        for (int i = 2; i <= n; i++) {
            int current = oneBack + twoBack;
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }
}
