package Revision.Shorting;

import java.util.Arrays;

public class BubbleShort {
    static void main(String[] args) {
        int[] arr = {1, 3, 2, 4, 5};
        bubbleShort(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void bubbleShort(int[] arr) {

        for (int i = 0; i < arr.length; i++) {
            boolean swap = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            if (!swap) break;
        }


    }
}
