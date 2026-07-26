package day6;

import java.util.ArrayList;
import java.util.List;

public class CourseSchedule {
    private static final int UNVISITED = 0;
    private static final int IN_PROGRESS = 1; // on the current DFS path
    private static final int DONE = 2;        // fully explored, provably cycle-free

    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] pair : prerequisites) {
            graph.get(pair[0]).add(pair[1]); // course -> its prerequisite
        }

        int[] state = new int[numCourses];
        for (int course = 0; course < numCourses; course++) {
            if (hasCycle(graph, course, state)) {
                return false;
            }
        }
        return true;
    }

    // Three states rather than a simple visited flag: meeting an IN_PROGRESS node
    // means we looped back onto the current path (a real cycle), whereas meeting a
    // DONE node is just a previously-cleared subgraph and is perfectly fine.
    private static boolean hasCycle(List<List<Integer>> graph, int node, int[] state) {
        if (state[node] == IN_PROGRESS) {
            return true;
        }
        if (state[node] == DONE) {
            return false;
        }
        state[node] = IN_PROGRESS;
        for (int next : graph.get(node)) {
            if (hasCycle(graph, next, state)) {
                return true;
            }
        }
        state[node] = DONE;
        return false;
    }
}
