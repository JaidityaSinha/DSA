package LinkedList;

public class MergeTwoSortedLinkedLists {
    public static class ListNode {
        int val;
        ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        ListNode t1 = list1, t2 = list2;

        while (t1 != null && t2 != null) {
            if (t1.val < t2.val) {
                temp.next = t1;
                temp = temp.next;
                t1 = t1.next;
            }

            else {
                temp.next = t2;
                temp = temp.next;
                t2 = t2.next;
            }
        }

        temp.next = (t1 == null) ? t2 : t1;

        return dummy.next;
    }
}
