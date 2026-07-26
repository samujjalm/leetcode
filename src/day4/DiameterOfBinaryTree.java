package day4;

import structures.TreeNode;

public class DiameterOfBinaryTree {
    private static int diameter;

    public static int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        height(root);
        return diameter;
    }

    // Returns the height of the subtree, while updating the best diameter seen.
    // The longest path THROUGH this node is leftHeight + rightHeight edges.
    private static int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = height(node.left);
        int right = height(node.right);
        diameter = Math.max(diameter, left + right);
        return 1 + Math.max(left, right);
    }
}
