package day3;

import structures.ListNode;
import testutil.Assert;

public class MergeKSortedListsTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("MergeKSortedListsTest: all assertions passed");
    }

    static void basicCase() {
        ListNode[] lists = {
                ListNode.fromArray(new int[]{1, 4, 5}),
                ListNode.fromArray(new int[]{1, 3, 4}),
                ListNode.fromArray(new int[]{2, 6})
        };
        ListNode merged = MergeKSortedLists.mergeKLists(lists);
        Assert.arrayEquals(new int[]{1, 1, 2, 3, 4, 4, 5, 6}, ListNode.toArray(merged), "all three lists merged in sorted order");
    }
}
