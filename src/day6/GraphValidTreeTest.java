package day6;

import testutil.Assert;

public class GraphValidTreeTest {
    public static void main(String[] args) {
        validTree();
        cycleIsNotATree();
        disconnectedIsNotATree();
        singleNode();
        System.out.println("GraphValidTreeTest: all assertions passed");
    }

    static void validTree() {
        Assert.isTrue(GraphValidTree.validTree(5, new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 4}}),
                "connected with exactly n-1 edges");
    }

    static void cycleIsNotATree() {
        Assert.isFalse(GraphValidTree.validTree(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {1, 3}, {1, 4}}),
                "5 edges for 5 nodes means a cycle");
    }

    static void disconnectedIsNotATree() {
        // Two separate edges over 4 nodes: only 2 edges, so the n-1 check rejects it.
        Assert.isFalse(GraphValidTree.validTree(4, new int[][]{{0, 1}, {2, 3}}),
                "too few edges to connect everything");
    }

    static void singleNode() {
        Assert.isTrue(GraphValidTree.validTree(1, new int[][]{}), "one node with no edges is a valid tree");
    }
}
