package day4;

import structures.TreeNode;
import testutil.Assert;

public class KthSmallestInBSTTest {
    public static void main(String[] args) {
        firstSmallest();
        thirdSmallest();
        System.out.println("KthSmallestInBSTTest: all assertions passed");
    }

    static void firstSmallest() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{3, 1, 4, null, 2});
        Assert.equals(1, KthSmallestInBST.kthSmallest(root, 1), "smallest value in the BST");
    }

    static void thirdSmallest() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{5, 3, 6, 2, 4, null, null, 1});
        Assert.equals(3, KthSmallestInBST.kthSmallest(root, 3), "in-order sequence is 1,2,3,4,5,6");
    }
}
