package Revision.Shorting.RevisionPractice.LastPractice;

import java.util.Arrays;

public class HeapShort {
    static void main(String[] args) {
        int[] arr = {1, 3, 2, 4, 5};
        heapShort(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void heapShort(int[] arr) {

        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, i, n);
        }

        for (int i = n - 1; i > 0; i--) {

            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, 0, i);

        }
    }

    private static void heapify(int[] arr, int i, int n) {

        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            heapify(arr, largest, n);
        }


    }
}
