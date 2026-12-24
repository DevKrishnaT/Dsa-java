package Revision.MonotonicStack;

import java.util.Stack;

public class TrapRainWater {
    static void main(String[] args) {
        int[] height = new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int ans = trap(height);
    }

    private static int trap(int[] heights) {
        Stack<Integer> st = new Stack<>();

        int ans = 0;
        for (int i = 0; i < heights.length; i++) {

            while (!st.isEmpty() && heights[i] > heights[st.peek()]) {
                int bottom = st.pop();

                if (st.isEmpty()) {
                    break;
                }

                int height = Math.min(heights[i], heights[st.peek()]) - heights[bottom];
                int width = i - st.peek() - 1;

                ans += height * width;
            }
            st.push(i);

        }
        return ans;
        
    }
}
