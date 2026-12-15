package LinkedList;

public class ReverseADLL {
    public static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public Node reverse(Node head) {
        Node last = null, curr = head;

        if (head == null)
            return null;

        while (curr != null) {
            last = curr.prev;
            curr.prev = curr.next;
            curr.next = last;

            curr = curr.prev;
        }

        return last.prev;
    }
}
