package StackAndQueue.src;

import java.util.ArrayList;
import java.util.Stack;

public class PreviousSmallerElement {
    public static ArrayList<Integer> prevSmaller(int[] arr) {
        int n = arr.length;
        Stack<Integer> stack = new Stack<>();
        ArrayList<Integer> list = new ArrayList<>();

        for (int num : arr) {
            while (!stack.isEmpty() && stack.peek() >= num)
                stack.pop();

            list.add((stack.isEmpty()) ? -1 : stack.peek());

            stack.push(num);
        }

        return list;
    }
}
