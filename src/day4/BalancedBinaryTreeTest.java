package day4;

import structures.TreeNode;
import testutil.Assert;

public class BalancedBinaryTreeTest {
    public static void main(String[] args) {
        balancedTree();
        unbalancedTree();
        emptyTree();
        System.out.println("BalancedBinaryTreeTest: all assertions passed");
    }

    static void balancedTree() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{3, 9, 20, null, null, 15, 7});
        Assert.isTrue(BalancedBinaryTree.isBalanced(root), "heights differ by at most 1 everywhere");
    }

    static void unbalancedTree() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{1, 2, 2, 3, 3, null, null, 4, 4});
        Assert.isFalse(BalancedBinaryTree.isBalanced(root), "left subtree is too deep");
    }

    static void emptyTree() {
        Assert.isTrue(BalancedBinaryTree.isBalanced(null), "empty tree is trivially balanced");
    }
}
