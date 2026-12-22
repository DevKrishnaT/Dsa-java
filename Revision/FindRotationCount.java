package Revision;

public class FindRotationCount {
    static void main(String[] args) {
        int[] arr = {5, 1, 2, 3, 4};
        int ans = findKRotation(arr);
        System.out.println(ans);
    }

    private static int findKRotation(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            if (arr[left] <= arr[right]) {
                return left;
            }
            int mid = left + (right - left) / 2;
            if (arr[mid] > arr[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return 0;
    }
}
