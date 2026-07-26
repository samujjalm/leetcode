package day3;

import structures.ListNode;
import testutil.Assert;

public class RemoveNthNodeFromEndTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("RemoveNthNodeFromEndTest: all assertions passed");
    }

    static void basicCase() {
        ListNode head = ListNode.fromArray(new int[]{1, 2, 3, 4, 5});
        ListNode result = RemoveNthNodeFromEnd.removeNthFromEnd(head, 2);
        Assert.arrayEquals(new int[]{1, 2, 3, 5}, ListNode.toArray(result), "2nd-from-end node (4) removed");
    }
}
