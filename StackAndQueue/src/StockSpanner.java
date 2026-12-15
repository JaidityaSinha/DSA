package StackAndQueue.src;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class StockSpanner {
    static class Pair {
        int val, ind;

        public Pair(int val, int ind) {
            this.val = val;
            this.ind = ind;
        }
    }

    ArrayDeque<Pair> stack;
    int ind = -1;

    public StockSpanner() {
        stack = new ArrayDeque<>();
        ind = -1;
    }

    public int next(int price) {
        ind++;
        while (!stack.isEmpty() && stack.peek().val <= price)
            stack.pop();

        int ans;

        if (!stack.isEmpty())
            ans = ind - stack.peek().ind;
        else
            ans = ind + 1;

        stack.push(new Pair(price, ind));


        return ans;
    }
}
