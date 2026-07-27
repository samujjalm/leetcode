package day9;

import testutil.Assert;

public class MeetingRoomsIITest {
    public static void main(String[] args) {
        needsTwoRooms();
        oneRoomSuffices();
        touchingReusesRoom();
        System.out.println("MeetingRoomsIITest: all assertions passed");
    }

    static void needsTwoRooms() {
        Assert.equals(2, MeetingRoomsII.minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}}),
                "[0,30] overlaps each of the others, but those two never overlap each other");
    }

    static void oneRoomSuffices() {
        Assert.equals(1, MeetingRoomsII.minMeetingRooms(new int[][]{{7, 10}, {2, 4}}), "sequential meetings share a room");
    }

    static void touchingReusesRoom() {
        // starts[s] < ends[e] is strict, so a meeting starting exactly at another's
        // end reuses the room rather than demanding a second.
        Assert.equals(1, MeetingRoomsII.minMeetingRooms(new int[][]{{1, 2}, {2, 3}}), "back-to-back needs one room");
    }
}
