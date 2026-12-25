package LinkedList;

import java.util.LinkedList;

public class BrowserHistory {
    public static class Node {
        String val;
        Node next;
        Node prev;

        public Node(String val) {
            this.val = val;
        }
    }

    Node head, curr;
    public BrowserHistory(String homepage) {
        head = new Node(homepage);
        curr = head;
    }

    public void visit(String url) {
        curr.next = new Node(url);
        curr.next.prev = curr;
        curr = curr.next;
    }

    public String back(int steps) {
        while (curr.prev != null && steps > 0) {
            curr = curr.prev;
            steps--;
        }

        return curr.val;
    }

    public String forward(int steps) {
        while (curr.next != null && steps > 0) {
            curr = curr.next;
            steps--;
        }

        return curr.val;
    }
}
