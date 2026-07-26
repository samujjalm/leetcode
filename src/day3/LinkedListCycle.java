package day3;

import structures.ListNode;

public class LinkedListCycle {
    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            // If there's a cycle, the faster pointer must eventually lap the slower one.
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }
}
