package day4;

import java.util.LinkedList;
import java.util.Queue;

import structures.TreeNode;

public class SerializeDeserializeBT {
    private static final String NULL_MARKER = "#";
    private static final String DELIM = ",";

    public static String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        buildString(root, sb);
        return sb.toString();
    }

    // Preorder with explicit null markers: recording where the nulls are is what
    // makes the structure unambiguous, so a single traversal is enough to rebuild it.
    private static void buildString(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append(NULL_MARKER).append(DELIM);
            return;
        }
        sb.append(node.val).append(DELIM);
        buildString(node.left, sb);
        buildString(node.right, sb);
    }

    public static TreeNode deserialize(String data) {
        Queue<String> tokens = new LinkedList<>();
        for (String token : data.split(DELIM)) {
            tokens.offer(token);
        }
        return buildTree(tokens);
    }

    private static TreeNode buildTree(Queue<String> tokens) {
        String token = tokens.poll();
        if (token == null || token.equals(NULL_MARKER)) {
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = buildTree(tokens);
        node.right = buildTree(tokens);
        return node;
    }
}
