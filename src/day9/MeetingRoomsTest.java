package day9;

import testutil.Assert;

public class MeetingRoomsTest {
    public static void main(String[] args) {
        conflicting();
        compatible();
        touchingIsFine();
        System.out.println("MeetingRoomsTest: all assertions passed");
    }

    static void conflicting() {
        Assert.isFalse(MeetingRooms.canAttendMeetings(new int[][]{{0, 30}, {5, 10}, {15, 20}}),
                "[0,30] overlaps the other two");
    }

    static void compatible() {
        // Unsorted input — the sort is what makes the adjacent-pairs check valid.
        Assert.isTrue(MeetingRooms.canAttendMeetings(new int[][]{{7, 10}, {2, 4}}), "no overlap once sorted");
    }

    static void touchingIsFine() {
        Assert.isTrue(MeetingRooms.canAttendMeetings(new int[][]{{1, 2}, {2, 3}}),
                "one ending as the next begins is not a conflict");
    }
}
