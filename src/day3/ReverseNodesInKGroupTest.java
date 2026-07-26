package day3;

import structures.ListNode;
import testutil.Assert;

public class ReverseNodesInKGroupTest {
    public static void main(String[] args) {
        groupSizeTwo();
        groupSizeThreeWithLeftoverTail();
        System.out.println("ReverseNodesInKGroupTest: all assertions passed");
    }

    static void groupSizeTwo() {
        ListNode head = ListNode.fromArray(new int[]{1, 2, 3, 4, 5});
        ListNode result = ReverseNodesInKGroup.reverseKGroup(head, 2);
        Assert.arrayEquals(new int[]{2, 1, 4, 3, 5}, ListNode.toArray(result), "pairs reversed; leftover single node untouched");
    }

    static void groupSizeThreeWithLeftoverTail() {
        ListNode head = ListNode.fromArray(new int[]{1, 2, 3, 4, 5});
        ListNode result = ReverseNodesInKGroup.reverseKGroup(head, 3);
        Assert.arrayEquals(new int[]{3, 2, 1, 4, 5}, ListNode.toArray(result), "first group of 3 reversed; leftover 2 nodes untouched");
    }
}
