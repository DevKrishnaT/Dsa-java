package Revision;

import java.util.HashSet;

public class MissingPostiveElement {
    static void main(String[] args) {
        int[] nums = new int[]{1};
        int ans = firstMissingPositive(nums);

    }

    public static int firstMissingPositive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        for (int i = 1; i < nums.length + 1; i++) {
            if (!set.contains(i)) {
                return i;
            }
        }

        return nums.length + 1;
    }
}
