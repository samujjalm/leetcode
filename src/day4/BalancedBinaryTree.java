package day4;

import structures.TreeNode;

public class BalancedBinaryTree {
    public static boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }

    // Returns the subtree height, or -1 as a sentinel meaning "already unbalanced".
    // Propagating the sentinel upward lets the whole check finish in one pass.
    private static int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = height(node.left);
        if (left == -1) return -1;
        int right = height(node.right);
        if (right == -1) return -1;
        if (Math.abs(left - right) > 1) return -1;
        return 1 + Math.max(left, right);
    }
}
