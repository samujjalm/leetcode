package day4;

import java.util.Arrays;

import structures.TreeNode;
import testutil.Assert;

public class ConstructBinaryTreeTest {
    public static void main(String[] args) {
        basicCase();
        singleNode();
        System.out.println("ConstructBinaryTreeTest: all assertions passed");
    }

    static void basicCase() {
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};
        TreeNode root = ConstructBinaryTree.buildTree(preorder, inorder);
        Assert.equals(Arrays.asList(3, 9, 20, null, null, 15, 7), TreeNode.toLevelOrder(root), "rebuilt tree matches");
    }

    static void singleNode() {
        TreeNode root = ConstructBinaryTree.buildTree(new int[]{-1}, new int[]{-1});
        Assert.equals(Arrays.asList(-1), TreeNode.toLevelOrder(root), "single-node tree");
    }
}
