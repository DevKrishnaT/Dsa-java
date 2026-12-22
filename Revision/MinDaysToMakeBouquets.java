package Revision;

public class MinDaysToMakeBouquets {
    static void main(String[] args) {
        int[] bloomDay = new int[]{1, 10, 3, 10, 2};
        int m = 3;
        int k = 1;
        int ans = minDays(bloomDay, m, k);
        System.out.println(ans);
    }

    private static int minDays(int[] bloomDay, int m, int k) {
        int min = bloomDay[0];
        int max = bloomDay[0];
        for (int num : bloomDay) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        int ans = -1;

        while (min <= max) {
            int mid = min + (max - min) / 2;

            if (FindDays(bloomDay, k, mid) >= m) {
                ans = mid;
                max = mid - 1;
            } else {
                min = mid + 1;
            }
        }
        return ans;
    }

    private static int FindDays(int[] bloomDay, int k, int mid) {
        int flowers = 0;
        int bouquets = 0;

        for (int num : bloomDay) {
            if (num <= mid) {
                flowers++;

                if (flowers == k) {
                    bouquets++;
                    flowers = 0;
                }
            } else {
                flowers = 0;
            }
        }
        return bouquets;
    }
}
