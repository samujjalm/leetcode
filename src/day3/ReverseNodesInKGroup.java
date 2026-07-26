package day3;

import structures.ListNode;

public class ReverseNodesInKGroup {
    public static ListNode reverseKGroup(ListNode head, int k) {
        ListNode node = head;
        for (int i = 0; i < k; i++) {
            if (node == null) {
                return head; // fewer than k nodes remain; leave this tail as-is
            }
            node = node.next;
        }

        // node now points just past this group. Reverse the rest of the list first,
        // then reverse this group and attach its tail to that already-reversed rest.
        ListNode newHead = reverseKGroup(node, k);

        ListNode prev = newHead;
        ListNode current = head;
        for (int i = 0; i < k; i++) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }
}
