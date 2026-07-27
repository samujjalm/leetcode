package day7;

import testutil.Assert;

public class NetworkDelayTimeTest {
    public static void main(String[] args) {
        reachesAll();
        unreachableNode();
        System.out.println("NetworkDelayTimeTest: all assertions passed");
    }

    static void reachesAll() {
        int[][] times = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        Assert.equals(2, NetworkDelayTime.networkDelayTime(times, 4, 2), "slowest node is reached at t=2");
    }

    static void unreachableNode() {
        // Signal starts at 2, but the only edge runs 1 -> 2, so node 1 is never reached.
        Assert.equals(-1, NetworkDelayTime.networkDelayTime(new int[][]{{1, 2, 1}}, 2, 2),
                "a node the signal cannot reach yields -1");
    }
}
