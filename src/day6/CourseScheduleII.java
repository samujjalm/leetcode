package day6;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class CourseScheduleII {
    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int[] inDegree = new int[numCourses];
        for (int[] pair : prerequisites) {
            // pair = [course, prerequisite]: the prerequisite unlocks the course.
            graph.get(pair[1]).add(pair[0]);
            inDegree[pair[0]]++;
        }

        // Kahn's algorithm: a course with in-degree 0 has no unmet prerequisites,
        // so it can be taken right now.
        Queue<Integer> ready = new LinkedList<>();
        for (int course = 0; course < numCourses; course++) {
            if (inDegree[course] == 0) {
                ready.offer(course);
            }
        }

        int[] order = new int[numCourses];
        int placed = 0;
        while (!ready.isEmpty()) {
            int course = ready.poll();
            order[placed++] = course;
            for (int next : graph.get(course)) {
                // Taking `course` satisfies one prerequisite of `next`.
                if (--inDegree[next] == 0) {
                    ready.offer(next);
                }
            }
        }

        // Fewer than numCourses placed means some courses never reached in-degree 0,
        // which can only happen if they sit in a cycle.
        return placed == numCourses ? order : new int[0];
    }
}
