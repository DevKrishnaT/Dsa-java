package Revision.MonotonicStack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class PreviousSmaller {
    static void main(String[] args) {
        int[] nums = new int[]{2, 3, 4, 5, 1};
        int[] ans = previousSmaller(nums);
        int[] ans2 = previousSmallerRightToLeft(nums);
        System.out.println(Arrays.toString(ans));
        System.out.println(Arrays.toString(ans2));
    }

    private static int[] previousSmallerRightToLeft(int[] nums) {
        int[] ans = new int[nums.length];
        Arrays.fill(ans, -1);
        Stack<Integer> st = new Stack<>();
        for (int i = nums.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] > nums[i]) {
                ans[st.pop()] = nums[i];
            }

            st.push(i);
        }
        return ans;
    }

    private static int[] previousSmaller(int[] nums) {
        int[] ans = new int[nums.length];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < nums.length; i++) {

            while (!st.isEmpty() && nums[st.peek()] > nums[i]) {
                st.pop();
            }

            ans[i] = st.isEmpty() ? -1 : nums[st.peek()];
            st.push(i);
        }
        return ans;
    }
}
