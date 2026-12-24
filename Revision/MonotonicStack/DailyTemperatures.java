package Revision.MonotonicStack;

import java.util.Arrays;
import java.util.Stack;

public class DailyTemperatures {
    static void main(String[] args) {
        int[] temperatures = new int[]{73, 74, 75, 71, 69, 72, 76, 73};
        int[] ans = dailyTemperatures(temperatures);
        System.out.println(Arrays.toString(ans));
    }

    private static int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st = new Stack<>();
        int[] warmerDays = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {
            while (!st.isEmpty() && temperatures[st.peek()] < temperatures[i]) {
                int prev = st.pop();
                warmerDays[prev] = i - prev;
            }

            st.push(i);
        }

        return warmerDays;
    }
}
