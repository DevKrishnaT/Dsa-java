package Revision.MonotonicStack;

import java.util.Stack;

public class SumSubarrayMins {
    static void main(String[] args) {
        int[] arr = new int[]{3, 1, 2, 4};
        int ans = sumSubarrayMins(arr);
        System.out.println(ans);
    }

    private static int sumSubarrayMins(int[] arr) {

        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        int[] PSE = new int[n];
        int[] NSE = new int[n];

        for (int i = 0; i < arr.length; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            PSE[i] = st.isEmpty() ? i + 1 : i - st.peek();
            st.push(i);
        }
        st.clear();

        for (int i = n - 1; i >= 0; i--) {

            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            NSE[i] = st.isEmpty() ? n - i : st.peek() - i;

            st.push(i);
        }

        long sum = 0;
        int module = 1_000_000_007;
        for (int i = 0; i < n; i++) {

            long contribution = (long) arr[i] * PSE[i] * NSE[i];

            sum = (sum + contribution) % module;
        }

        return (int) sum;

    }
}
