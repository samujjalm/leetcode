package day4;

import structures.TreeNode;
import testutil.Assert;

public class BinaryTreeMaxPathSumTest {
    public static void main(String[] args) {
        basicCase();
        negativeValuesAreSkipped();
        allNegative();
        System.out.println("BinaryTreeMaxPathSumTest: all assertions passed");
    }

    static void basicCase() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{1, 2, 3});
        Assert.equals(6, BinaryTreeMaxPathSum.maxPathSum(root), "2 + 1 + 3 peaks at the root");
    }

    static void negativeValuesAreSkipped() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{-10, 9, 20, null, null, 15, 7});
        Assert.equals(42, BinaryTreeMaxPathSum.maxPathSum(root), "15 + 20 + 7 = 42, skipping the negative root");
    }

    static void allNegative() {
        // Every branch hurts, so the answer is the single least-bad node — the path
        // must contain at least one node, so 0 is not a valid answer here.
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{-3});
        Assert.equals(-3, BinaryTreeMaxPathSum.maxPathSum(root), "a single negative node is still the best path");
    }
}
