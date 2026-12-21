package Revision;

public class MySqrt {
    static void main(String[] args) {

        int x = 2147395599;
        int ans = mySqrt(x);
        System.out.println(ans);
    }

    private static int mySqrt(int x) {
        int left = 1;
        int right = x / 2;
        int ans = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (mid * mid == x) {
                return mid;
            } else if (mid * mid < x) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }
}
