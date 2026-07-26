package day4;

import structures.TreeNode;
import testutil.Assert;

public class SameTreeTest {
    public static void main(String[] args) {
        identicalTrees();
        differentStructure();
        bothEmpty();
        System.out.println("SameTreeTest: all assertions passed");
    }

    static void identicalTrees() {
        TreeNode p = TreeNode.fromLevelOrder(new Integer[]{1, 2, 3});
        TreeNode q = TreeNode.fromLevelOrder(new Integer[]{1, 2, 3});
        Assert.isTrue(SameTree.isSameTree(p, q), "same values and same shape");
    }

    static void differentStructure() {
        // Same values present, but 2 hangs on opposite sides — shape matters.
        TreeNode p = TreeNode.fromLevelOrder(new Integer[]{1, 2});
        TreeNode q = TreeNode.fromLevelOrder(new Integer[]{1, null, 2});
        Assert.isFalse(SameTree.isSameTree(p, q), "same values but mirrored shape is not the same tree");
    }

    static void bothEmpty() {
        Assert.isTrue(SameTree.isSameTree(null, null), "two empty trees are the same");
    }
}
