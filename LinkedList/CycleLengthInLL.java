package LinkedList;

public class CycleLengthInLL {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public int lengthOfLoop(Node head) {
        Node slow = head, fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                int cnt = 0;
                fast = fast.next;

                while (slow != fast) {
                    fast = fast.next;
                    cnt++;
                }

                return cnt;
            }
        }

        return 0;
    }
}
