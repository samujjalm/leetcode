package day4;

import structures.TreeNode;

public class ValidateBST {
    public static boolean isValidBST(TreeNode root) {
        return validate(root, null, null);
    }

    // Every node must fall strictly within an open range inherited from its ancestors —
    // checking only against the immediate parent is not enough, since a deep-left
    // descendant of a right child must still exceed that earlier ancestor.
    private static boolean validate(TreeNode node, Integer min, Integer max) {
        if (node == null) {
            return true;
        }
        if (min != null && node.val <= min) return false;
        if (max != null && node.val >= max) return false;
        return validate(node.left, min, node.val)
                && validate(node.right, node.val, max);
    }
}
