package day3;

import structures.ListNode;
import testutil.Assert;

public class MergeTwoSortedListsTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("MergeTwoSortedListsTest: all assertions passed");
    }

    static void basicCase() {
        ListNode list1 = ListNode.fromArray(new int[]{1, 2, 4});
        ListNode list2 = ListNode.fromArray(new int[]{1, 3, 4});
        ListNode merged = MergeTwoSortedLists.mergeTwoLists(list1, list2);
        Assert.arrayEquals(new int[]{1, 1, 2, 3, 4, 4}, ListNode.toArray(merged), "interleaved merge stays sorted");
    }
}
