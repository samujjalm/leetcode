package day7;

public class RedundantConnection {
    public static int[] findRedundantConnection(int[][] edges) {
        int[] parent = new int[edges.length + 1]; // nodes are 1-indexed
        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }

        for (int[] edge : edges) {
            int rootA = find(parent, edge[0]);
            int rootB = find(parent, edge[1]);
            // Both endpoints already share a root, so this edge closes a cycle.
            // Because edges are processed in input order, the FIRST such edge is
            // also the last one that could be removed — exactly what's asked for.
            if (rootA == rootB) {
                return edge;
            }
            parent[rootA] = rootB;
        }
        return new int[0];
    }

    private static int find(int[] parent, int node) {
        while (parent[node] != node) {
            parent[node] = parent[parent[node]]; // path compression
            node = parent[node];
        }
        return node;
    }
}
