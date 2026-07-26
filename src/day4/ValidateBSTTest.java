package day4;

import structures.TreeNode;
import testutil.Assert;

public class ValidateBSTTest {
    public static void main(String[] args) {
        validBST();
        invalidBST();
        deepViolationPassesParentCheck();
        System.out.println("ValidateBSTTest: all assertions passed");
    }

    static void validBST() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{2, 1, 3});
        Assert.isTrue(ValidateBST.isValidBST(root), "1 < 2 < 3");
    }

    static void invalidBST() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{5, 1, 4, null, null, 3, 6});
        Assert.isFalse(ValidateBST.isValidBST(root), "4 is in the right subtree of 5 but smaller than it");
    }

    static void deepViolationPassesParentCheck() {
        // 3 is correctly greater than its parent 4's left-child requirement relative to 4,
        // but violates the ancestor 5's lower bound — a parent-only check would wrongly pass.
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{5, 4, 6, null, null, 3, 7});
        Assert.isFalse(ValidateBST.isValidBST(root), "must validate against inherited ancestor bounds, not just the parent");
    }
}
