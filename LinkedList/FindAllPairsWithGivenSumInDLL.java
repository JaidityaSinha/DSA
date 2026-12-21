package LinkedList;

import java.util.ArrayList;

public class FindAllPairsWithGivenSumInDLL {
    public static class Node {
        int data;
        Node next, prev;

        public Node(int data) {
            this.data = data;
        }
    }

    public ArrayList<ArrayList<Integer>> givenSumPairs(Node head, int target) {
        // code here
        Node left = head;
        Node right = head;

        while (right.next != null) {
            right = right.next;
        }

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        while (left.data < right.data) {
            if (left.data + right.data == target){
                ArrayList<Integer> ans = new ArrayList<>();
                ans.add(left.data);
                ans.add(right.data);

                list.add(ans);
                left = left.next;
            }

            else if (left.data + right.data > target) {
                right = right.prev;
            }

            else {
                left = left.next;
            }


        }

        return list;
    }
}
