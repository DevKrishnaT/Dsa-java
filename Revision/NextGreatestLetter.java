package Revision;

import java.util.HashSet;

public class NextGreatestLetter {
    static void main(String[] args) {
        char[] letters = new char[]{'c', 'f', 'j'};
        char target = 'a';
        char ans = nextGreatestLetter(letters, target);
    }

    private static char nextGreatestLetter(char[] letters, char target) {
        int left = 0;
        int right = letters.length;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (letters[mid] == target) {
                left = mid + 1;
            } else {
                right = mid + 1;
            }
        }

        return letters[left % letters.length];
    }
}
