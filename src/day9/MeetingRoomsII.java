package day9;

import java.util.Arrays;

public class MeetingRoomsII {
    public static int minMeetingRooms(int[][] intervals) {
        int n = intervals.length;
        // Separate the starts and ends and sort each independently. The pairing
        // between a specific start and end no longer matters — only how many
        // meetings are open at once, which is a pure counting question.
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0;
        int maxRooms = 0;
        int s = 0;
        int e = 0;
        while (s < n) {
            if (starts[s] < ends[e]) {
                rooms++;   // a meeting begins before the earliest one ends
                s++;
                maxRooms = Math.max(maxRooms, rooms);
            } else {
                rooms--;   // a room frees up first, so reuse it
                e++;
            }
        }
        return maxRooms;
    }
}
