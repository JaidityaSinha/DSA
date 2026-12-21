package LinkedList;

public class RotateALL {
    public static class ListNode {
        int val;
        ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0)
            return head;

        int len = 1;
        ListNode temp = head;

        while (temp.next != null) {
            len++;
            temp = temp.next;
        }

        k %= len;

        if (k == 0)
            return head;

        temp.next = head;

        temp = head;

        int hmm = len - k;

        while (hmm > 1) {
            temp = temp.next;
            hmm--;
        }

        head = temp.next;
        temp.next = null;

        return head;

    }
}
