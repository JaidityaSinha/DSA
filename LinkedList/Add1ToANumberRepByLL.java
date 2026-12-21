package LinkedList;

public class Add1ToANumberRepByLL {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public Node addOne(Node head) {
        int carry = helper(head);

        if (carry == 1) {
            Node newNode = new Node(1);
            newNode.next = head;
            head = newNode;
        }

        return head;
    }

    private int helper(Node temp) {
        if (temp == null)
            return 1;

        int carry = helper(temp.next);

        temp.data += carry;

        if (temp.data == 10) {
            temp.data = 0;
            return 1;
        }

        return 0;
    }
}
