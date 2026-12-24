package LinkedList;

import java.util.PriorityQueue;

public class FlattenLinkedList {
    public static class Node {
        int data;
        Node next, bottom;

        public Node(int data) {
            this.data = data;
        }
    }

    public Node flatten(Node head) {
        Node dummy = new Node(-1);
        Node temp = dummy;
        Node t = head;

        PriorityQueue<Node> priorityQueue = new PriorityQueue<>(
                (a,b) -> Integer.compare(a.data, b.data)
        );

        while (t != null) {
            priorityQueue.add(t);
            t = t.next;
        }

        while (!priorityQueue.isEmpty()) {
            Node curr = priorityQueue.remove();

            if (curr.bottom != null)
                priorityQueue.add(curr.bottom);

            temp.bottom = curr;
            temp = temp.bottom;
        }

        return dummy.bottom;
    }

}
