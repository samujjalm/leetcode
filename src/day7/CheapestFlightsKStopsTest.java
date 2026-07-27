package day7;

import testutil.Assert;

public class CheapestFlightsKStopsTest {
    public static void main(String[] args) {
        oneStopAllowed();
        stopLimitForcesPricierRoute();
        directOnly();
        System.out.println("CheapestFlightsKStopsTest: all assertions passed");
    }

    static void oneStopAllowed() {
        int[][] flights = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};
        Assert.equals(700, CheapestFlightsKStops.findCheapestPrice(4, flights, 0, 3, 1),
                "0->1->3 costs 700; the cheaper 0->1->2->3 (400) needs 2 stops");
    }

    static void stopLimitForcesPricierRoute() {
        int[][] flights = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        Assert.equals(200, CheapestFlightsKStops.findCheapestPrice(3, flights, 0, 2, 1),
                "with 1 stop allowed the 200 route wins");
    }

    static void directOnly() {
        // This is exactly why Dijkstra fails: the cheapest path is ruled out by hop count.
        int[][] flights = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        Assert.equals(500, CheapestFlightsKStops.findCheapestPrice(3, flights, 0, 2, 0),
                "with 0 stops only the direct 500 flight qualifies");
    }
}
