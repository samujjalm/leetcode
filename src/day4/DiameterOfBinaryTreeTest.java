package day4;

import structures.TreeNode;
import testutil.Assert;

public class DiameterOfBinaryTreeTest {
    public static void main(String[] args) {
        basicCase();
        singleNode();
        pathNotThroughRoot();
        System.out.println("DiameterOfBinaryTreeTest: all assertions passed");
    }

    static void basicCase() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{1, 2, 3, 4, 5});
        Assert.equals(3, DiameterOfBinaryTree.diameterOfBinaryTree(root), "longest path 4-2-1-3 has 3 edges");
    }

    static void singleNode() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{1});
        Assert.equals(0, DiameterOfBinaryTree.diameterOfBinaryTree(root), "a single node has diameter 0");
    }

    static void pathNotThroughRoot() {
        // Longest path lives entirely inside the right subtree, never touching the root.
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{1, null, 2, 3, 4, 5, 6});
        Assert.equals(3, DiameterOfBinaryTree.diameterOfBinaryTree(root), "diameter can bypass the root");
    }
}
