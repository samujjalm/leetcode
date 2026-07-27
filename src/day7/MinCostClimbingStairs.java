package day7;

public class MinCostClimbingStairs {
    public static int minCostClimbingStairs(int[] cost) {
        // Walk backwards: the cost of standing on step i is cost[i] plus the cheaper
        // of the two places you can go next. Computing right-to-left means both of
        // those are already known when step i is reached.
        int oneAhead = 0; // cost from beyond the top
        int twoAhead = 0;
        for (int i = cost.length - 1; i >= 0; i--) {
            int current = cost[i] + Math.min(oneAhead, twoAhead);
            twoAhead = oneAhead;
            oneAhead = current;
        }
        // You may start from either step 0 or step 1.
        return Math.min(oneAhead, twoAhead);
    }
}
