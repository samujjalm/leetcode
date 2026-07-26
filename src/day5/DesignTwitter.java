package day5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class DesignTwitter {
    private static final int FEED_SIZE = 10;

    // A global, ever-increasing counter acts as a timestamp, so tweets are
    // comparable across users without needing real clock time.
    private int timeCounter = 0;

    private final Map<Integer, List<int[]>> tweets = new HashMap<>(); // userId -> [time, tweetId]
    private final Map<Integer, Set<Integer>> following = new HashMap<>();

    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[]{timeCounter++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        // Min-heap by timestamp capped at FEED_SIZE keeps the 10 most recent tweets
        // among the user's own plus everyone they follow.
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        Set<Integer> sources = new HashSet<>(following.getOrDefault(userId, Set.of()));
        sources.add(userId); // a user always sees their own tweets

        for (int source : sources) {
            for (int[] tweet : tweets.getOrDefault(source, List.of())) {
                minHeap.offer(tweet);
                if (minHeap.size() > FEED_SIZE) {
                    minHeap.poll();
                }
            }
        }

        // Draining a min-heap yields oldest first, so reverse into newest-first order.
        List<Integer> feed = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            feed.add(minHeap.poll()[1]);
        }
        java.util.Collections.reverse(feed);
        return feed;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return; // following yourself is already implicit
        }
        following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees = following.get(followerId);
        if (followees != null) {
            followees.remove(followeeId);
        }
    }
}
