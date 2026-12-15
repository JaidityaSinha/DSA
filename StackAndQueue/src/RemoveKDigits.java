package StackAndQueue.src;

import java.util.ArrayDeque;

public class RemoveKDigits {
    public String removeKDigits(String num, int k) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < num.length(); i++) {
            while (!stack.isEmpty() && k > 0 && stack.peek() > num.charAt(i)) {
                stack.pop();
                k--;
            }

            stack.push(num.charAt(i));
        }

        while (k > 0) {
            stack.pop();
            k--;
        }

        if (stack.isEmpty())
            return "0";

        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty())
            sb.append(stack.removeLast());

        int i = 0;

        while (i < sb.length() - 1 && sb.charAt(i) == '0')
            i++;
        sb.delete(0, i);

        return sb.toString();
    }
}
