package day4;

import structures.TreeNode;
import testutil.Assert;

public class SubtreeOfAnotherTreeTest {
    public static void main(String[] args) {
        isASubtree();
        notASubtree();
        System.out.println("SubtreeOfAnotherTreeTest: all assertions passed");
    }

    static void isASubtree() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{3, 4, 5, 1, 2});
        TreeNode subRoot = TreeNode.fromLevelOrder(new Integer[]{4, 1, 2});
        Assert.isTrue(SubtreeOfAnotherTree.isSubtree(root, subRoot), "subRoot matches the left subtree exactly");
    }

    static void notASubtree() {
        // The candidate matches shape/values partially, but has an extra node, so the
        // match must be exact, not just "contains these values".
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{3, 4, 5, 1, 2, null, null, null, null, 0});
        TreeNode subRoot = TreeNode.fromLevelOrder(new Integer[]{4, 1, 2});
        Assert.isFalse(SubtreeOfAnotherTree.isSubtree(root, subRoot), "an extra descendant breaks the exact match");
    }
}
