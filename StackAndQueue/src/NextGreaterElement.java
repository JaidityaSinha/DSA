package StackAndQueue.src;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class NextGreaterElement {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= arr[i])
                stack.pop();

            if (stack.isEmpty())
                list.addFirst(-1);
            else
                list.addFirst(stack.peek());

            stack.push(arr[i]);
        }

        return list;
    }
}
