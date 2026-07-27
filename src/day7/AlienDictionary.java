package day7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class AlienDictionary {
    public static String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> graph = new HashMap<>();
        Map<Character, Integer> inDegree = new HashMap<>();
        for (String w : words) {
            for (char c : w.toCharArray()) {
                graph.putIfAbsent(c, new HashSet<>());
                inDegree.putIfAbsent(c, 0);
            }
        }

        // Each adjacent pair of words reveals at most ONE ordering fact: the first
        // position where they differ. Everything after that position says nothing.
        for (int i = 0; i < words.length - 1; i++) {
            String a = words[i];
            String b = words[i + 1];
            int min = Math.min(a.length(), b.length());
            // A longer word cannot precede its own prefix — that ordering is invalid.
            if (a.length() > b.length() && a.startsWith(b)) {
                return "";
            }
            for (int j = 0; j < min; j++) {
                if (a.charAt(j) != b.charAt(j)) {
                    if (graph.get(a.charAt(j)).add(b.charAt(j))) {
                        inDegree.put(b.charAt(j), inDegree.get(b.charAt(j)) + 1);
                    }
                    break; // only the first difference is informative
                }
            }
        }

        Queue<Character> ready = new LinkedList<>();
        for (Map.Entry<Character, Integer> e : inDegree.entrySet()) {
            if (e.getValue() == 0) {
                ready.offer(e.getKey());
            }
        }

        StringBuilder order = new StringBuilder();
        while (!ready.isEmpty()) {
            char c = ready.poll();
            order.append(c);
            for (char next : graph.get(c)) {
                inDegree.put(next, inDegree.get(next) - 1);
                if (inDegree.get(next) == 0) {
                    ready.offer(next);
                }
            }
        }
        // Missing letters means a cycle — the ordering contradicts itself.
        return order.length() == inDegree.size() ? order.toString() : "";
    }
}
