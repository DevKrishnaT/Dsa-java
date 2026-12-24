package Revision.MonotonicStack;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElementsII {
    static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 4, 3};
        int[] ans = nextGreaterElement(nums);
        System.out.println(Arrays.toString(ans));
    }

    private static int[] nextGreaterElement(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans, -1);
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n * 2; i++) {

            System.out.println(i % n);

            while (!st.isEmpty() && nums[st.peek()] < nums[i % n]) {
                int popped = st.pop();
                ans[popped] = nums[i % n];
            }

            if (i < n) {
                st.push(i);
            }


        }
        System.out.println(st);

        return ans;
    }
}
