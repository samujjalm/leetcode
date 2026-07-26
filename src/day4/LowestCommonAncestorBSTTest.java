package day4;

import structures.TreeNode;
import testutil.Assert;

public class LowestCommonAncestorBSTTest {
    public static void main(String[] args) {
        splitAtRoot();
        oneNodeIsAncestorOfOther();
        System.out.println("LowestCommonAncestorBSTTest: all assertions passed");
    }

    static void splitAtRoot() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{6, 2, 8, 0, 4, 7, 9});
        TreeNode lca = LowestCommonAncestorBST.lowestCommonAncestor(root, new TreeNode(2), new TreeNode(8));
        Assert.equals(6, lca.val, "2 and 8 split at the root");
    }

    static void oneNodeIsAncestorOfOther() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{6, 2, 8, 0, 4, 7, 9});
        TreeNode lca = LowestCommonAncestorBST.lowestCommonAncestor(root, new TreeNode(2), new TreeNode(4));
        Assert.equals(2, lca.val, "a node can be its own descendant's LCA");
    }
}
