package LinkedList;

public class ReverseNodesInKGroup {
    public static class ListNode {
        int val;
        ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head, prevNode = null, nextNode = null;

        while (temp != null) {
            ListNode KthNode = findKthNode(temp, k);

            if (KthNode == null)
                break;

            nextNode = KthNode.next;
            KthNode.next = null;

            ListNode newHead = reverse(temp);

            if (temp == head)
                head = newHead;

            if (prevNode != null)
                prevNode.next = newHead;

            prevNode = temp;
            temp = nextNode;
        }

        if (prevNode != null)
            prevNode.next = nextNode;

        return head;
    }

    private ListNode reverse(ListNode head) {
        if (head == null || head.next == null)
            return head;

        ListNode temp = head, prev = null;

        while (temp != null) {
            ListNode next = temp.next;
            temp.next = prev;

            prev = temp;
            temp = next;
        }

        return prev;
    }

    private ListNode findKthNode(ListNode temp, int k) {
        ListNode KthNode = temp;
        k--;

        while (temp != null && KthNode != null && k > 0) {
            KthNode = KthNode.next;
            k--;
        }

        return KthNode;
    }
}
