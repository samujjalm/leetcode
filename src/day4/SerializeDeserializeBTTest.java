package day4;

import java.util.Arrays;

import structures.TreeNode;
import testutil.Assert;

public class SerializeDeserializeBTTest {
    public static void main(String[] args) {
        roundTrip();
        emptyTree();
        skewedTree();
        System.out.println("SerializeDeserializeBTTest: all assertions passed");
    }

    static void roundTrip() {
        TreeNode root = TreeNode.fromLevelOrder(new Integer[]{1, 2, 3, null, null, 4, 5});
        String encoded = SerializeDeserializeBT.serialize(root);
        TreeNode rebuilt = SerializeDeserializeBT.deserialize(encoded);
        Assert.equals(Arrays.asList(1, 2, 3, null, null, 4, 5), TreeNode.toLevelOrder(rebuilt), "round-trips to the same tree");
    }

    static void emptyTree() {
        String encoded = SerializeDeserializeBT.serialize(null);
        Assert.isTrue(SerializeDeserializeBT.deserialize(encoded) == null, "null round-trips to null");
    }

    static void skewedTree() {
        // Two trees with the same values but different shapes must serialize differently,
        // which is exactly what the explicit null markers guarantee.
        TreeNode leftSkewed = TreeNode.fromLevelOrder(new Integer[]{1, 2});
        TreeNode rightSkewed = TreeNode.fromLevelOrder(new Integer[]{1, null, 2});
        Assert.isFalse(SerializeDeserializeBT.serialize(leftSkewed).equals(SerializeDeserializeBT.serialize(rightSkewed)),
                "mirrored shapes must not serialize identically");
    }
}
