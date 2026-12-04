package Revision;

import java.util.HashSet;

public class LongestConsecutive {
    static void main(String[] args) {
        int[] nums = new int[]{100, 4, 200, 1, 3, 2};
        int longestAns = longestConsecutive(nums);
        System.out.println(longestAns);
    }

    private static int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int longest = 1;
        for (int num : nums) {
            if (!set.contains(num - 1)) {
                int consicutive = 0;
                while (set.contains(num)) {
                    consicutive++;
                    num++;
                }

                longest = Math.max(longest, consicutive);
            }

        }
        return longest;
    }
}
