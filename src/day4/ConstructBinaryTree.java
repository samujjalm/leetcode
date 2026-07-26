package day4;

import java.util.HashMap;
import java.util.Map;

import structures.TreeNode;

public class ConstructBinaryTree {
    private static Map<Integer, Integer> inorderIndex;
    private static int preorderPos;

    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        inorderIndex = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderIndex.put(inorder[i], i);
        }
        preorderPos = 0;
        return build(preorder, 0, inorder.length - 1);
    }

    // preorder gives the root first; inorder tells us how many nodes fall in the
    // left subtree, which is exactly what's needed to split the remaining range.
    private static TreeNode build(int[] preorder, int left, int right) {
        if (left > right) {
            return null;
        }
        int rootVal = preorder[preorderPos++];
        TreeNode root = new TreeNode(rootVal);
        int mid = inorderIndex.get(rootVal);
        root.left = build(preorder, left, mid - 1);
        root.right = build(preorder, mid + 1, right);
        return root;
    }
}
