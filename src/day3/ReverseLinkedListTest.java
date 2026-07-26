package day3;

import structures.ListNode;
import testutil.Assert;

public class ReverseLinkedListTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("ReverseLinkedListTest: all assertions passed");
    }

    static void basicCase() {
        ListNode head = ListNode.fromArray(new int[]{1, 2, 3, 4, 5});
        ListNode reversed = ReverseLinkedList.reverseList(head);
        Assert.arrayEquals(new int[]{5, 4, 3, 2, 1}, ListNode.toArray(reversed), "list reversed end to end");
    }
}
