package day4;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import structures.TreeNode;
import testutil.Assert;

public class BinaryTreeLevelOrderTest {
    public static void main(String[] args) {
        basicCase();
        emptyTree();
        System.out.println("BinaryTreeLevelOrderTest: all assertions passed");
    }

    static void basicCase() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{3, 9, 20, null, null, 15, 7});
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(3),
                Arrays.asList(9, 20),
                Arrays.asList(15, 7)
        );
        Assert.equals(expected, BinaryTreeLevelOrder.levelOrder(root), "nodes grouped by level, left to right");
    }

    static void emptyTree() {
        Assert.equals(Collections.emptyList(), BinaryTreeLevelOrder.levelOrder(null), "empty tree yields no levels");
    }
}
