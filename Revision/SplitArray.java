package Revision;

public class SplitArray {
    static void main(String[] args) {
        int[] nums = new int[]{7, 2, 5, 10, 8};
        int k = 2;
        int ans = splitArray(nums, k);
        System.out.println(ans);
    }

    private static int splitArray(int[] nums, int k) {

        int min = findMaxElement(nums);
        int max = SumOfDigits(nums);
        int ans = -1;
        while (min <= max) {
            int mid = min + (max - min) / 2;
            if (isValid(nums, k, mid)) {
                ans = mid;
                max = mid - 1;
            } else {
                min = mid + 1;
            }
        }
        return ans;
    }

    private static boolean isValid(int[] nums, int k, int mid) {
        int sum = 0;
        int count = 1;
        for (int num : nums) {
            if (num + sum > mid) {
                count++;
                sum = num;

                if (count > k) return false;
            } else {
                sum += num;
            }
        }
        return true;
    }

    private static int SumOfDigits(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return sum;
    }

    private static int findMaxElement(int[] nums) {
        int max = Integer.MIN_VALUE;
        for (int num : nums) {
            max = Math.max(num, max);
        }
        return max;
    }
}
