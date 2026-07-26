package day4;

import structures.TreeNode;

public class LowestCommonAncestorBST {
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode current = root;
        while (current != null) {
            // Both targets are smaller — the LCA must be in the left subtree.
            if (p.val < current.val && q.val < current.val) {
                current = current.left;
            } else if (p.val > current.val && q.val > current.val) {
                current = current.right;
            } else {
                // The targets split here (or one IS this node) — this is the LCA.
                return current;
            }
        }
        return null;
    }
}
