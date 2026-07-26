package day3;

import structures.ListNode;
import testutil.Assert;

public class LinkedListCycleTest {
    public static void main(String[] args) {
        hasCycle();
        noCycle();
        System.out.println("LinkedListCycleTest: all assertions passed");
    }

    static void hasCycle() {
        ListNode a = new ListNode(3);
        ListNode b = new ListNode(2);
        ListNode c = new ListNode(0);
        ListNode d = new ListNode(-4);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = b; // cycle back into the list
        Assert.isTrue(LinkedListCycle.hasCycle(a), "list has a cycle back to node b");
    }

    static void noCycle() {
        ListNode head = ListNode.fromArray(new int[]{1, 2, 3});
        Assert.isFalse(LinkedListCycle.hasCycle(head), "plain list has no cycle");
    }
}
