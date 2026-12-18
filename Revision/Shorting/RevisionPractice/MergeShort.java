package Revision.Shorting.RevisionPractice;

import java.util.Arrays;

public class MergeShort {
    static void main(String[] args) {
        int[] arr = {1, 3, 2, 4, 5};
        mergeShort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }

    private static void mergeShort(int[] arr, int low, int high) {

        if (low >= high) {
            return;
        }
        int mid = low + (high - low) / 2;
        mergeShort(arr, low, mid);
        mergeShort(arr, mid + 1, high);

        merge(arr, low, mid, high);
    }

    private static void merge(int[] arr, int low, int mid, int high) {

        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= high) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        while (j <= high) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        for (int x = 0; x < temp.length; x++) {
            arr[low + x] = temp[x];
        }
    }
}
