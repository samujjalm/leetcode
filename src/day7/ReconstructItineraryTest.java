package day7;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class ReconstructItineraryTest {
    public static void main(String[] args) {
        linearRoute();
        greedyWouldStrandItself();
        System.out.println("ReconstructItineraryTest: all assertions passed");
    }

    static void linearRoute() {
        List<List<String>> tickets = Arrays.asList(
                Arrays.asList("MUC", "LHR"), Arrays.asList("JFK", "MUC"),
                Arrays.asList("SFO", "SJC"), Arrays.asList("LHR", "SFO"));
        Assert.equals(Arrays.asList("JFK", "MUC", "LHR", "SFO", "SJC"),
                ReconstructItinerary.findItinerary(tickets), "single chain of flights");
    }

    static void greedyWouldStrandItself() {
        // Taking ATL before SFO from JFK is lexicographically smaller AND correct here,
        // but the route must still consume every ticket — Hierholzer guarantees that.
        List<List<String>> tickets = Arrays.asList(
                Arrays.asList("JFK", "SFO"), Arrays.asList("JFK", "ATL"),
                Arrays.asList("SFO", "ATL"), Arrays.asList("ATL", "JFK"),
                Arrays.asList("ATL", "SFO"));
        Assert.equals(Arrays.asList("JFK", "ATL", "JFK", "SFO", "ATL", "SFO"),
                ReconstructItinerary.findItinerary(tickets), "uses all 5 tickets, smallest order");
    }
}
