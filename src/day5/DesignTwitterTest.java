package day5;

import java.util.Arrays;
import java.util.Collections;

import testutil.Assert;

public class DesignTwitterTest {
    public static void main(String[] args) {
        basicSequence();
        feedCapsAtTen();
        System.out.println("DesignTwitterTest: all assertions passed");
    }

    static void basicSequence() {
        DesignTwitter twitter = new DesignTwitter();
        twitter.postTweet(1, 5);
        Assert.equals(Arrays.asList(5), twitter.getNewsFeed(1), "a user sees their own tweet");
        twitter.follow(1, 2);
        twitter.postTweet(2, 6);
        Assert.equals(Arrays.asList(6, 5), twitter.getNewsFeed(1), "newest first, including the followee's tweet");
        twitter.unfollow(1, 2);
        Assert.equals(Arrays.asList(5), twitter.getNewsFeed(1), "unfollowing removes their tweets from the feed");
        Assert.equals(Collections.emptyList(), twitter.getNewsFeed(99), "a user with no tweets has an empty feed");
    }

    static void feedCapsAtTen() {
        DesignTwitter twitter = new DesignTwitter();
        for (int i = 1; i <= 12; i++) {
            twitter.postTweet(1, i);
        }
        Assert.equals(Arrays.asList(12, 11, 10, 9, 8, 7, 6, 5, 4, 3), twitter.getNewsFeed(1),
                "only the 10 most recent tweets, newest first");
    }
}
