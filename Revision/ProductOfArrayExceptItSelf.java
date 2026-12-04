package Revision;

import java.util.Arrays;
import java.util.HashSet;

public class ProductOfArrayExceptItSelf {
    static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 4};
        int[] ans = productExceptSelf(nums);
        System.out.println(Arrays.toString(ans));
    }

    private static int[] productExceptSelf(int[] nums) {
        
        int[] ans = new int[nums.length];

        int prefix = 1;
        for (int i = 0; i < nums.length; i++) {
            ans[i] = prefix;
            prefix *= nums[i];
        }

        int suffix = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            ans[i] *= suffix;
            suffix *= nums[i];
        }

        return ans;
    }
}
