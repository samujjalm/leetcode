package day6;

import testutil.Assert;

public class CloneGraphTest {
    public static void main(String[] args) {
        cloneIsDeepAndPreservesCycles();
        nullInput();
        singleNodeNoNeighbors();
        System.out.println("CloneGraphTest: all assertions passed");
    }

    static void cloneIsDeepAndPreservesCycles() {
        // Classic square: 1-2, 2-3, 3-4, 4-1 (undirected, so full of cycles).
        CloneGraph.Node n1 = new CloneGraph.Node(1);
        CloneGraph.Node n2 = new CloneGraph.Node(2);
        CloneGraph.Node n3 = new CloneGraph.Node(3);
        CloneGraph.Node n4 = new CloneGraph.Node(4);
        n1.neighbors.add(n2); n1.neighbors.add(n4);
        n2.neighbors.add(n1); n2.neighbors.add(n3);
        n3.neighbors.add(n2); n3.neighbors.add(n4);
        n4.neighbors.add(n1); n4.neighbors.add(n3);

        CloneGraph.Node copy = CloneGraph.cloneGraph(n1);

        Assert.equals(1, copy.val, "clone's head value");
        Assert.isTrue(copy != n1, "the clone must be a distinct object");
        Assert.equals(2, copy.neighbors.size(), "node 1 has two neighbours");
        Assert.isTrue(copy.neighbors.get(0) != n2, "neighbours must be clones, not originals");
        Assert.equals(2, copy.neighbors.get(0).val, "first neighbour is node 2");
        // Walking 1 -> 2 -> back to 1 must land on the CLONE of 1, proving the cycle
        // was rebuilt against clones rather than recursing forever.
        Assert.isTrue(copy.neighbors.get(0).neighbors.get(0) == copy, "cycle points back to the clone");
    }

    static void nullInput() {
        Assert.isTrue(CloneGraph.cloneGraph(null) == null, "null graph clones to null");
    }

    static void singleNodeNoNeighbors() {
        CloneGraph.Node solo = new CloneGraph.Node(7);
        CloneGraph.Node copy = CloneGraph.cloneGraph(solo);
        Assert.equals(7, copy.val, "value copied");
        Assert.isTrue(copy != solo, "distinct object");
        Assert.isTrue(copy.neighbors.isEmpty(), "no neighbours to clone");
    }
}
