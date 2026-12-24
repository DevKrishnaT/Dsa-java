package Revision.MonotonicStack;

import java.util.Stack;

public class MaximalRectangle {
    static void main(String[] args) {
        char[][] matrix = new char[][]{{'1', '0', '1', '0', '0'}, {'1', '0', '1', '1', '1'}, {'1', '1', '1', '1', '1'}, {'1', '0', '0', '1', '0'}};
        int ans = maximalRectangle(matrix);
        System.out.println(ans);
    }

    private static int maximalRectangle(char[][] matrix) {
        int[] heights = new int[matrix[0].length];
        int max = 0;
        for (char[] chars : matrix) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (chars[j] == '1') {
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }

            max = Math.max(max, FindLargestRectangleArea(heights));
        }
        return max;
    }

    private static int FindLargestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int max = 0;
        for (int i = 0; i <= heights.length; i++) {
            int currentHeight = (i == heights.length) ? 0 : heights[i];

            while (!st.isEmpty() && heights[st.peek()] > currentHeight) {
                int prev = st.pop();
                int width = (st.isEmpty() ? i : i - st.peek() - 1);
                max = Math.max(max, width * heights[prev]);
            }
            st.push(i);
        }
        return max;
    }
}
