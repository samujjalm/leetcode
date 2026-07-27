package day9;

public class JumpGame {
    public static boolean canJump(int[] nums) {
        // Walk backwards, tracking the leftmost index from which the end is reachable.
        // If index i can reach that goal, then i becomes the new goal — so the
        // question collapses to whether the goal ever slides all the way to 0.
        int goal = nums.length - 1;
        for (int i = nums.length - 2; i >= 0; i--) {
            if (i + nums[i] >= goal) {
                goal = i;
            }
        }
        return goal == 0;
    }
}
