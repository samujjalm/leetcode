package day4;

import java.util.ArrayDeque;
import java.util.Deque;

import structures.TreeNode;

public class KthSmallestInBST {
    public static int kthSmallest(TreeNode root, int k) {
        // An in-order traversal of a BST visits values in ascending order,
        // so the k-th node visited is the k-th smallest.
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        int count = 0;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            if (++count == k) {
                return current.val;
            }
            current = current.right;
        }
        return -1;
    }
}
