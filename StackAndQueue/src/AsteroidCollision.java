package StackAndQueue.src;

import java.util.ArrayList;
import java.util.List;

public class AsteroidCollision {
    public int[] asteroidCollision(int[] asteroids) {
        List<Integer> stack = new ArrayList<>();
        int n = asteroids.length;

        for (int curr : asteroids) {
            if (curr > 0)
                stack.addLast(curr);
            else {
                while (!stack.isEmpty() && stack.getLast() > 0 && stack.getLast() < Math.abs(curr))
                    stack.removeLast();

                if (!stack.isEmpty() && stack.getLast() == Math.abs(curr))
                    stack.removeLast();
                else if (stack.isEmpty() || stack.getLast() < 0) {
                    stack.addLast(curr);
                }
            }
        }

        return stack.stream().mapToInt(Integer::intValue).toArray();
    }
}
