package day6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CloneGraph {
    public static class Node {
        public int val;
        public List<Node> neighbors;

        public Node(int val) {
            this.val = val;
            this.neighbors = new ArrayList<>();
        }
    }

    public static Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        return dfs(node, new HashMap<>());
    }

    // The map does double duty: it remembers which originals are already cloned
    // (so cycles terminate) and it translates an original into its clone.
    private static Node dfs(Node original, Map<Node, Node> cloned) {
        Node existing = cloned.get(original);
        if (existing != null) {
            return existing;
        }
        Node copy = new Node(original.val);
        // Register BEFORE recursing, otherwise a cycle back to this node would
        // recurse forever instead of finding the in-progress clone.
        cloned.put(original, copy);
        for (Node neighbor : original.neighbors) {
            copy.neighbors.add(dfs(neighbor, cloned));
        }
        return copy;
    }
}
