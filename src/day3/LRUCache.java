package day3;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    private static class Node {
        final int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(0, 0); // dummy; head.next = most recently used
    private final Node tail = new Node(0, 0); // dummy; tail.prev = least recently used

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }
        remove(node);
        insertAtFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node existing = map.get(key);
        if (existing != null) {
            remove(existing);
        }
        Node node = new Node(key, value);
        map.put(key, node);
        insertAtFront(node);

        if (map.size() > capacity) {
            Node leastRecentlyUsed = tail.prev;
            remove(leastRecentlyUsed);
            map.remove(leastRecentlyUsed.key);
        }
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertAtFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}
