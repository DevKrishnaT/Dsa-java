package Revision.Shorting;

import java.util.Arrays;

public class InsertionShort {
    static void main(String[] args) {
        int[] arr = {1, 3, 2, 4, 5};
        insertionShort(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void insertionShort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;

        }
    }
}
