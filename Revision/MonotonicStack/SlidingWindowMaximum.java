package Revision.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class SlidingWindowMaximum {
    static void main(String[] args) {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        int[] ans = maxSlidingWindow(nums, k);
        System.out.println(Arrays.toString(ans));

    }

    public static int[] maxSlidingWindow(int[] nums, int k) {
        int[] ans = new int[nums.length - k + 1];
        Deque<Integer> dequeue = new ArrayDeque<>();
        int left = 0;
        for (int i = 0; i < nums.length; i++) {

            while (!dequeue.isEmpty() && nums[dequeue.peekLast()] < nums[i]) {
                dequeue.pollLast();
            }

            dequeue.offerLast(i);


            while (!dequeue.isEmpty() && dequeue.peekFirst() < left) {
                dequeue.pollFirst();
            }

            if (i >= k - 1) {
                ans[i - k + 1] = nums[dequeue.peekFirst()];
                left++;
            }

        }
        return ans;
    }
}
