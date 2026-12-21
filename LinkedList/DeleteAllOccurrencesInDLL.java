package LinkedList;

public class DeleteAllOccurrencesInDLL {
    public static class Node {
        int data;
        Node next, prev;

        public Node(int data) {
            this.data = data;
        }
    }

    public Node deleteAllOccurOfX(Node head, int x) {
        Node temp = head;

        while (temp != null) {
            if (temp.data == x) {
                Node prev = temp.prev, next = temp.next;

                if (temp == head)
                    head = head.next;

                if (prev != null)
                    prev.next = next;
                if (next != null)
                    next.prev = prev;
            }

            temp = temp.next;
        }

        return head;
    }
}
