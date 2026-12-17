package Hashing;

public class ContainerWithMostWater {
    static void main(String[] args) {
        int[] heights = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int ans = maxArea(heights);
        System.out.println(ans);
    }

    private static int maxArea(int[] heights) {
        int max = Integer.MIN_VALUE;

        int left = 0;
        int right = heights.length - 1;
        while (left < right) {
            int water = (right - left) * Math.min(heights[left], heights[right]);
            max = Math.max(water, max);
            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return max;
    }
}
