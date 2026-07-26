package day4;

import java.util.Arrays;

import structures.TreeNode;
import testutil.Assert;

public class InvertBinaryTreeTest {
    public static void main(String[] args) {
        basicCase();
        emptyTree();
        System.out.println("InvertBinaryTreeTest: all assertions passed");
    }

    static void basicCase() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{4, 2, 7, 1, 3, 6, 9});
        TreeNode inverted = InvertBinaryTree.invertTree(root);
        Assert.equals(Arrays.asList(4, 7, 2, 9, 6, 3, 1), TreeNode.toLevelOrder(inverted), "tree mirrored");
    }

    static void emptyTree() {
        Assert.isTrue(InvertBinaryTree.invertTree(null) == null, "inverting null returns null");
    }
}
