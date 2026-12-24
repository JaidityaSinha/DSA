package LinkedList;

import java.util.Collections;
import java.util.PriorityQueue;

public class MergeKSortedLists {
    public static class ListNode {
        int val;
        ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode mergeKLists(ListNode[] lists) {

        if (lists == null || lists.length == 0)
            return null;

        PriorityQueue<ListNode> priorityQueue = new PriorityQueue<>(
                (a,b) -> Integer.compare(a.val,b.val)
        );

        ListNode dummy = new ListNode(-1), temp = dummy;

        for (ListNode node : lists) {
            if (node != null)
                priorityQueue.add(node);
        }

        while (!priorityQueue.isEmpty()) {
            ListNode curr = priorityQueue.remove();

            if (curr.next != null)
                priorityQueue.add(curr.next);

            temp.next = curr;
            temp = temp.next;
        }

        return dummy.next;
    }
}
