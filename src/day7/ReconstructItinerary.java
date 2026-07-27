package day7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class ReconstructItinerary {
    public static List<String> findItinerary(List<List<String>> tickets) {
        // Min-heap per airport so the lexicographically smallest destination is
        // always taken first, which is what makes the result the smallest itinerary.
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        for (List<String> ticket : tickets) {
            graph.computeIfAbsent(ticket.get(0), x -> new PriorityQueue<>()).offer(ticket.get(1));
        }

        // Hierholzer's algorithm for an Eulerian path: walk greedily until stuck,
        // then prepend the dead-end airports on the way back out. A naive greedy walk
        // can strand itself; this repairs that by building the route in reverse.
        LinkedList<String> route = new LinkedList<>();
        dfs("JFK", graph, route);
        return route;
    }

    private static void dfs(String airport, Map<String, PriorityQueue<String>> graph, LinkedList<String> route) {
        PriorityQueue<String> next = graph.get(airport);
        while (next != null && !next.isEmpty()) {
            dfs(next.poll(), graph, route);
        }
        // Added only after every outgoing ticket is used, so the first airport to be
        // added is the final destination — hence addFirst.
        route.addFirst(airport);
    }
}
