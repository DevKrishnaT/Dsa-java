package Revision;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    static void main(String[] args) {
        int[] nums = new int[]{-100, -70, -60, 110, 120, 130, 160};
        List<List<Integer>> ans = threeSum(nums);
        System.out.println(ans);
    }

    private static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> subArrays = new ArrayList<>();
        if (nums.length <= 2) {
            return subArrays;
        }

        Arrays.sort(nums);

        for (int first = 0; first < nums.length - 2; first++) {
            if (first > 0) {
                if (nums[first] == nums[first - 1]) {
                    continue;
                }
            }

            int left = first + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[first] + nums[left] + nums[right];
                if (sum == 0) {
                    subArrays.add(new ArrayList<>(Arrays.asList(nums[first], nums[left], nums[right])));
                    left++;
                    right--;
                    while (nums[left] == nums[left - 1] && left < right) left++;
                    while (nums[right] == nums[right + 1] && left < right) right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }

        }
        return subArrays;
    }
}
