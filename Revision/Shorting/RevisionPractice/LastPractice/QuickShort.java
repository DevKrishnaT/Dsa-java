package Revision.Shorting.RevisionPractice.LastPractice;

import java.util.Arrays;

public class QuickShort {
    static void main(String[] args) {
        int[] arr = {1, 3, 2, 4, 5};
        quickShort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }

    private static void quickShort(int[] arr, int low, int high) {
        if (low < high) {
            int pivot = partition(arr, low, high);

            quickShort(arr, low, pivot - 1);
            quickShort(arr, pivot + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {

        int pivot = arr[high];

        int i = low - 1;
        for (int j = 0; j < high; j++) {

            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;


        return i + 1;
    }
}
