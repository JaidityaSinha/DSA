package StackAndQueue.src;

import java.util.ArrayDeque;

public class AreaOfLargestRectangleInHistogram {
    public int largestRectangleArea(int[] heights) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int n = heights.length;

        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] > heights[i]) {
                int element = stack.pop();
                int nsei = i;
                int psei = (stack.isEmpty()) ? -1 : stack.peek();

                int area = heights[element] * (nsei - psei - 1);

                maxArea = Math.max(maxArea, area);
            }

            stack.push(i);
        }

        while (!stack.isEmpty()) {
            int element = stack.pop();
            int nsei = n;
            int psei = (stack.isEmpty()) ? -1 : stack.peek();

            int area = heights[element] * (nsei - psei - 1);

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}
