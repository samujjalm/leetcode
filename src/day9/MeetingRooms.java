package day9;

import java.util.Arrays;

public class MeetingRooms {
    public static boolean canAttendMeetings(int[][] intervals) {
        // Sorted by start, only ADJACENT pairs can conflict — if meeting i doesn't
        // clash with i+1, it cannot clash with anything later either.
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 1; i < intervals.length; i++) {
            // A meeting ending exactly when the next begins is not a conflict.
            if (intervals[i][0] < intervals[i - 1][1]) {
                return false;
            }
        }
        return true;
    }
}
