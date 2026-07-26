package day4;

import structures.TreeNode;
import testutil.Assert;

public class MaxDepthBinaryTreeTest {
    public static void main(String[] args) {
        basicCase();
        emptyTree();
        System.out.println("MaxDepthBinaryTreeTest: all assertions passed");
    }

    static void basicCase() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{3, 9, 20, null, null, 15, 7});
        Assert.equals(3, MaxDepthBinaryTree.maxDepth(root), "depth of the classic example tree");
    }

    static void emptyTree() {
        Assert.equals(0, MaxDepthBinaryTree.maxDepth(null), "empty tree has depth 0");
    }
}
