package day4;

import structures.TreeNode;
import testutil.Assert;

public class CountGoodNodesTest {
    public static void main(String[] args) {
        basicCase();
        rootAlwaysCounts();
        System.out.println("CountGoodNodesTest: all assertions passed");
    }

    static void basicCase() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{3, 1, 4, 3, null, 1, 5});
        Assert.equals(4, CountGoodNodes.goodNodes(root), "good nodes: 3(root), 4, 5, and the deeper 3");
    }

    static void rootAlwaysCounts() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{1});
        Assert.equals(1, CountGoodNodes.goodNodes(root), "the root is always good — nothing above it");
    }
}
