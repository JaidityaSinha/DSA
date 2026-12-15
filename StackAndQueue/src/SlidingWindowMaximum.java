package StackAndQueue.src;

import java.util.ArrayDeque;

public class SlidingWindowMaximum {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        int index = 0;

        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (!stack.isEmpty() && stack.peekLast() <= i - k)
                stack.removeLast();

            while (!stack.isEmpty() && nums[stack.peekFirst()] <= nums[i])
                stack.removeFirst();

            stack.push(i);

            if (i >= k - 1)
                ans[index++] = nums[stack.peekLast()];
        }

        return ans;
    }
}
