package Revision.MonotonicStack;

import java.util.Arrays;
import java.util.Stack;

public class AsteroidCollision {
    static void main(String[] args) {
        int[] asteroids = new int[]{10, 2, -5};
        int[] ans = asteroidCollision(asteroids);
        System.out.println(Arrays.toString(ans));
    }

    private static int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < asteroids.length; i++) {
            while (!st.isEmpty() && asteroids[i] < 0 && st.peek() > 0) {
                int diff = asteroids[i] + st.peek();

                if (diff < 0) {
                    st.pop();
                } else if (diff > 0) {
                    asteroids[i] = 0;
                } else {
                    st.pop();
                    asteroids[i] = 0;
                }
            }

            if (asteroids[i] != 0) {
                st.push(asteroids[i]);
            }
        }
        
        int i = 0;
        int[] ans = new int[st.size()];
        for (int num : st) {
            ans[i++] = num;
        }

        return ans;
    }
}
