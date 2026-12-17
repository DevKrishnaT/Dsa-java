package Hashing;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ShortedTwoSum {
    static void main(String[] args) {
        int[] numbers = {2, 7, 11, 15};
        int target = 9;
        int[] ans = twoSum(numbers, target);
        System.out.println(Arrays.toString(ans));
    }

    private static int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            int total = numbers[left] + numbers[right];

            if (total == target) {
                return new int[]{left + 1, right + 1};
            } else if (total < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{};

    }
}
