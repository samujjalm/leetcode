package day3;

import testutil.Assert;

public class CopyListWithRandomPointerTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("CopyListWithRandomPointerTest: all assertions passed");
    }

    static void basicCase() {
        // Classic LeetCode example: [[7,null],[13,0],[11,4],[10,2],[1,0]]
        CopyListWithRandomPointer.Node n0 = new CopyListWithRandomPointer.Node(7);
        CopyListWithRandomPointer.Node n1 = new CopyListWithRandomPointer.Node(13);
        CopyListWithRandomPointer.Node n2 = new CopyListWithRandomPointer.Node(11);
        CopyListWithRandomPointer.Node n3 = new CopyListWithRandomPointer.Node(10);
        CopyListWithRandomPointer.Node n4 = new CopyListWithRandomPointer.Node(1);
        n0.next = n1;
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n1.random = n0;
        n2.random = n4;
        n3.random = n2;
        n4.random = n0;

        CopyListWithRandomPointer.Node copyHead = CopyListWithRandomPointer.copyRandomList(n0);

        // Same values, in the same order, via next pointers.
        CopyListWithRandomPointer.Node[] originals = {n0, n1, n2, n3, n4};
        CopyListWithRandomPointer.Node copy = copyHead;
        for (int i = 0; i < originals.length; i++) {
            Assert.equals(originals[i].val, copy.val, "value at position " + i);
            Assert.isTrue(copy != originals[i], "clone must be a distinct object at position " + i);
            copy = (i < originals.length - 1) ? copy.next : copy;
        }

        // Random pointers on the clone must point to clones, matching the original structure.
        Assert.isTrue(copyHead.random == null, "n0's random is null");
        Assert.equals(copyHead.val, copyHead.next.random.val, "n1's random clone has the same value as n0");
        Assert.equals(n4.val, copyHead.next.next.random.val, "n2's random clone has the same value as n4");
        Assert.isTrue(copyHead.next.next.random != n4, "n2's random clone must not be the original n4");
    }
}
