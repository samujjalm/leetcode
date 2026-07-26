package day3;

import testutil.Assert;

public class TimeBasedKeyValueStoreTest {
    public static void main(String[] args) {
        basicSequence();
        System.out.println("TimeBasedKeyValueStoreTest: all assertions passed");
    }

    static void basicSequence() {
        TimeBasedKeyValueStore store = new TimeBasedKeyValueStore();
        store.set("foo", "bar", 1);
        Assert.equals("bar", store.get("foo", 1), "exact timestamp match");
        Assert.equals("bar", store.get("foo", 3), "later timestamp returns the latest set value");
        store.set("foo", "bar2", 4);
        Assert.equals("bar2", store.get("foo", 4), "exact match on second set");
        Assert.equals("bar2", store.get("foo", 5), "later timestamp returns the newest value");
        Assert.equals("", store.get("foo", 0), "no value set yet at this timestamp");
    }
}
