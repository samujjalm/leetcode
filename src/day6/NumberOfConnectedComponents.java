package day6;

public class NumberOfConnectedComponents {
    public static int countComponents(int n, int[][] edges) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Start by assuming every node is its own component, then every edge that
        // joins two DIFFERENT components reduces the count by one. An edge inside a
        // component changes nothing.
        int components = n;
        for (int[] edge : edges) {
            int rootA = find(parent, edge[0]);
            int rootB = find(parent, edge[1]);
            if (rootA != rootB) {
                parent[rootA] = rootB;
                components--;
            }
        }
        return components;
    }

    private static int find(int[] parent, int node) {
        while (parent[node] != node) {
            parent[node] = parent[parent[node]]; // path compression
            node = parent[node];
        }
        return node;
    }
}
