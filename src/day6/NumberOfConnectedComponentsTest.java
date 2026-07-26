package day6;

import testutil.Assert;

public class NumberOfConnectedComponentsTest {
    public static void main(String[] args) {
        twoComponents();
        noEdges();
        redundantEdgeChangesNothing();
        System.out.println("NumberOfConnectedComponentsTest: all assertions passed");
    }

    static void twoComponents() {
        Assert.equals(2, NumberOfConnectedComponents.countComponents(5, new int[][]{{0, 1}, {1, 2}, {3, 4}}),
                "{0,1,2} and {3,4}");
    }

    static void noEdges() {
        Assert.equals(4, NumberOfConnectedComponents.countComponents(4, new int[][]{}),
                "every isolated node is its own component");
    }

    static void redundantEdgeChangesNothing() {
        // The second edge joins nodes already in the same component, so the count holds.
        Assert.equals(1, NumberOfConnectedComponents.countComponents(2, new int[][]{{0, 1}, {1, 0}}),
                "a duplicate edge does not reduce the count twice");
    }
}
