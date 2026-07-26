package day3;

import java.util.HashMap;
import java.util.Map;

public class CopyListWithRandomPointer {
    public static class Node {
        public int val;
        public Node next;
        public Node random;

        public Node(int val) {
            this.val = val;
        }
    }

    public static Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        // First pass: create every clone, mapped from its original.
        Map<Node, Node> originalToClone = new HashMap<>();
        Node current = head;
        while (current != null) {
            originalToClone.put(current, new Node(current.val));
            current = current.next;
        }

        // Second pass: wire up next/random using the mapping — every pointer
        // an original node has, its clone gets the equivalent clone pointer.
        current = head;
        while (current != null) {
            Node clone = originalToClone.get(current);
            clone.next = originalToClone.get(current.next);
            clone.random = originalToClone.get(current.random);
            current = current.next;
        }

        return originalToClone.get(head);
    }
}
