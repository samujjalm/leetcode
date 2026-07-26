package day3;

public class FindTheDuplicateNumber {
    public static int findDuplicate(int[] nums) {
        // Treat nums as a function i -> nums[i]; a repeated value means two
        // indices point to the same next value, which creates a cycle —
        // exactly Floyd's cycle detection, applied to an implicit linked list.
        int slow = nums[0];
        int fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}
