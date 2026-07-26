package day4;

import structures.TreeNode;

public class BinaryTreeMaxPathSum {
    private static int best;

    public static int maxPathSum(TreeNode root) {
        best = Integer.MIN_VALUE;
        gain(root);
        return best;
    }

    // Returns the best sum of a path that STARTS at this node and goes down one side
    // (so a parent can extend it). Meanwhile, the best path that PEAKS at this node —
    // using both children — is a candidate for the global answer but can't be extended.
    private static int gain(TreeNode node) {
        if (node == null) {
            return 0;
        }
        // A negative branch is worse than taking nothing, so clamp it to 0.
        int left = Math.max(gain(node.left), 0);
        int right = Math.max(gain(node.right), 0);
        best = Math.max(best, node.val + left + right);
        return node.val + Math.max(left, right);
    }
}
