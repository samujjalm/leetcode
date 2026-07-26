package day4;

import java.util.Arrays;

import structures.TreeNode;
import testutil.Assert;

public class BinaryTreeRightSideViewTest {
    public static void main(String[] args) {
        basicCase();
        rightmostComesFromLeftSubtree();
        System.out.println("BinaryTreeRightSideViewTest: all assertions passed");
    }

    static void basicCase() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{1, 2, 3, null, 5, null, 4});
        Assert.equals(Arrays.asList(1, 3, 4), BinaryTreeRightSideView.rightSideView(root), "rightmost node per level");
    }

    static void rightmostComesFromLeftSubtree() {
        // Level 2's only node hangs off the LEFT child, so it is still the rightmost
        // visible node on its level — the answer isn't just "follow right pointers".
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{1, 2, 3, 4});
        Assert.equals(Arrays.asList(1, 3, 4), BinaryTreeRightSideView.rightSideView(root), "deepest level's node comes from the left subtree");
    }
}
