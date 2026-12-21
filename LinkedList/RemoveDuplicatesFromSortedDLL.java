package LinkedList;

public class RemoveDuplicatesFromSortedDLL {
    public static class Node {
        int data;
        Node prev, next;

        public Node(int data) {
            this.data = data;
        }
    }

    Node removeDuplicates(Node headRef) {
        Node temp = headRef;

        while (temp != null && temp.next != null) {
            Node next = temp.next;

            while (next != null && next.data == temp.data) {
                next = next.next;
            }

            temp.next = next;
            if (next != null)
                next.prev = temp;

            temp = temp.next;
        }

        return headRef;
    }
}
