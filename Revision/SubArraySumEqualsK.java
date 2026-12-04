package Revision;

import java.util.HashMap;

public class SubArraySumEqualsK {
    static void main(String[] args) {
        int[] nums = new int[]{1, 1, 1};
        int k = 2;
        int ans = subArraySum(nums, k);
        System.out.println(ans);
    }

    private static int subArraySum(int[] nums, int k) {
        int ans = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int prefixSum = 0;

        for (int num : nums) {
            prefixSum += num;
            if (map.containsKey(prefixSum - k)) {
                ans += map.get(prefixSum - k);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return ans;
    }
}
