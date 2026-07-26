package day3;

import testutil.Assert;

public class LRUCacheTest {
    public static void main(String[] args) {
        basicSequence();
        System.out.println("LRUCacheTest: all assertions passed");
    }

    static void basicSequence() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        Assert.equals(1, cache.get(1), "1 is present");
        cache.put(3, 3); // evicts key 2 (least recently used)
        Assert.equals(-1, cache.get(2), "2 was evicted");
        cache.put(4, 4); // evicts key 1 (least recently used)
        Assert.equals(-1, cache.get(1), "1 was evicted");
        Assert.equals(3, cache.get(3), "3 is present");
        Assert.equals(4, cache.get(4), "4 is present");
    }
}
