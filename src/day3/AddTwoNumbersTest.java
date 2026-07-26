package day3;

import structures.ListNode;
import testutil.Assert;

public class AddTwoNumbersTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("AddTwoNumbersTest: all assertions passed");
    }

    static void basicCase() {
        ListNode l1 = ListNode.fromArray(new int[]{2, 4, 3}); // represents 342
        ListNode l2 = ListNode.fromArray(new int[]{5, 6, 4}); // represents 465
        ListNode sum = AddTwoNumbers.addTwoNumbers(l1, l2);
        Assert.arrayEquals(new int[]{7, 0, 8}, ListNode.toArray(sum), "342 + 465 = 807");
    }
}
