package LinkedList;

public class AddTwoNumbers {
    public static class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      public ListNode(int val) {
          this.val = val;
      }
      public ListNode(int val, ListNode next) {
          this.val = val; this.next = next;
      }
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode mover = new ListNode(-1);
        ListNode head = mover;
        int carry = 0;

        if (l1 == null && l2 == null)
            return null;

        while (l1 != null || l2 != null || carry != 0) {
            int val1 = 0, val2 = 0;
            if (l1 != null)
                val1 = l1.val;
            if (l2 != null)
                val2 = l2.val;

            int total = val1 + val2 + carry;

            int goingInNode = total % 10;
            carry = total / 10;

            ListNode newNode = new ListNode(goingInNode);
            mover.next = newNode;
            mover = mover.next;

            if (l1 != null)
                l1 = l1.next;
            if (l2 != null)
                l2 = l2.next;
        }

        return head.next;
    }
}
