package day6;

public class GraphValidTree {
    public static boolean validTree(int n, int[][] edges) {
        // A tree on n nodes has exactly n-1 edges. Too few can't connect everything;
        // too many guarantees a cycle. Checking this first means the union pass only
        // has to prove connectivity.
        if (edges.length != n - 1) {
            return false;
        }

        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int[] edge : edges) {
            int rootA = find(parent, edge[0]);
            int rootB = find(parent, edge[1]);
            // Both endpoints already share a root, so this edge closes a cycle.
            // With exactly n-1 edges, one cycle also implies a disconnected piece.
            if (rootA == rootB) {
                return false;
            }
            parent[rootA] = rootB;
        }
        return true;
    }

    // Path-compressing find: points each visited node straight at the root so
    // later lookups are near-constant.
    private static int find(int[] parent, int node) {
        while (parent[node] != node) {
            parent[node] = parent[parent[node]];
            node = parent[node];
        }
        return node;
    }
}
