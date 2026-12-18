package Revision.Shorting;

import java.util.Arrays;

public class SelectionShort {
    static void main(String[] args) {
        int[] arr = {1, 3, 2, 4, 5};
        selectionShort(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void selectionShort(int[] arr) {

        for (int i = 0; i < arr.length; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }
}
