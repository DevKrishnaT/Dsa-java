package Revision;

public class SearchIIn2DMetrix {
    static void main(String[] args) {
        int[][] matrix = new int[][]{{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        int target = 3;
        boolean ans = searchMatrix(matrix, target);
        System.out.println(ans);
    }

    private static boolean searchMatrix(int[][] matrix, int target) {
        int left = 0;
        int right = matrix.length - 1;
        int cols = matrix[0].length;

        while (left <= right) {
            int mid = left + (right - left) / 2;


            if (target >= matrix[mid][0] && target <= matrix[mid][cols - 1]) {
                int low = 0;
                int high = cols - 1;

                while (low <= high) {
                    int midOfRow = low + (high - low) / 2;
                    if (matrix[mid][midOfRow] == target) {
                        return true;
                    } else if (matrix[mid][midOfRow] < target) {
                        low = midOfRow + 1;
                    } else {
                        high = midOfRow - 1;
                    }
                }
                return false;
            } else if (target < matrix[mid][0]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return false;
    }
}
