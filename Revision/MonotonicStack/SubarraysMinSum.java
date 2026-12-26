package Revision.MonotonicStack;

import java.util.Stack;

public class SubarraysMinSum {
    static void main(String[] args) {
        int[] arr = new int[]{3, 1, 2, 4};
        int ans = sumSubarrayMins(arr);
    }

    private static int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] pse = new int[n];
        int[] nse = new int[n];

        for (int i = 0; i < arr.length; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            pse[i] = st.isEmpty() ? i + 1 : i - st.peek();
        }
        st.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            nse[i] = st.isEmpty() ? n - i : st.peek() - i;

            st.push(i);

        }

        long sum = 0;
        int module = 1_000_000_007;
        for (int i = 0; i < n; i++) {
            long contribution = (long) arr[i] * nse[i] * pse[i];
            sum = (sum + contribution) % module;
        }

        return (int) sum;
    }
}
