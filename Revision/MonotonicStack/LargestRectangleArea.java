package Revision.MonotonicStack;

import java.util.Stack;

public class LargestRectangleArea {
    static void main(String[] args) {
        int[] heights = new int[]{2, 1, 5, 6, 2, 3};
        int ans = largestRectangleArea(heights);
        System.out.println(ans);
    }

    private static int largestRectangleArea(int[] heights) {

        Stack<Integer> st = new Stack<>();
        int max = 0;
        for (int i = 0; i <= heights.length; i++) {

            int currentHeight = (i == heights.length)
                    ? 0
                    : heights[i];

            while (!st.isEmpty() && heights[st.peek()] > currentHeight) {
                int prev = st.pop();

                int width = st.isEmpty()
                        ? i
                        : i - st.peek() - 1;

                int area = width * heights[prev];
                max = Math.max(area, max);

            }


            st.push(i);


        }

        return max;
    }
}
