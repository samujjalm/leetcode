package day3;

import structures.ListNode;
import testutil.Assert;

public class ReorderListTest {
    public static void main(String[] args) {
        evenLength();
        oddLength();
        System.out.println("ReorderListTest: all assertions passed");
    }

    static void evenLength() {
        ListNode head = ListNode.fromArray(new int[]{1, 2, 3, 4});
        ReorderList.reorderList(head);
        Assert.arrayEquals(new int[]{1, 4, 2, 3}, ListNode.toArray(head), "even-length reorder");
    }

    static void oddLength() {
        ListNode head = ListNode.fromArray(new int[]{1, 2, 3, 4, 5});
        ReorderList.reorderList(head);
        Assert.arrayEquals(new int[]{1, 5, 2, 4, 3}, ListNode.toArray(head), "odd-length reorder");
    }
}
