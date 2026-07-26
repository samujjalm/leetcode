package day4;

import structures.TreeNode;

public class CountGoodNodes {
    public static int goodNodes(TreeNode root) {
        return count(root, Integer.MIN_VALUE);
    }

    // maxSoFar is the largest value on the path from the root down to this node.
    // A node is "good" when nothing on that path is strictly greater than it.
    private static int count(TreeNode node, int maxSoFar) {
        if (node == null) {
            return 0;
        }
        int good = (node.val >= maxSoFar) ? 1 : 0;
        int newMax = Math.max(maxSoFar, node.val);
        return good + count(node.left, newMax) + count(node.right, newMax);
    }
}
