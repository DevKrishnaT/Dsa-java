package Revision.MonotonicStack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class NextGreaterElement {
    static void main(String[] args) {
        int[] nums1 = new int[]{4, 1, 2};
        int[] nums2 = new int[]{1, 3, 4, 2};
        int[] ans = nextGreaterElement(nums1, nums2);
        System.out.println(Arrays.toString(ans));
    }

    private static int[] nextGreaterElement(int[] nums1, int[] nums2) {

        HashMap<Integer, Integer> map = new HashMap<>();

        Stack<Integer> st = new Stack<>();
        for (int num : nums2) {
            while (!st.isEmpty() && st.peek() < num) {
                int popped = st.pop();
                map.put(popped, num);
            }


            st.push(num);
        }

        int[] nextGreater = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            nextGreater[i] = map.getOrDefault(nums1[i], -1);
        }

        return nextGreater;
    }
}
