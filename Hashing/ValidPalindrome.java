package Hashing;

import java.util.Arrays;
import java.util.Collections;

public class ValidPalindrome {
    static void main(String[] args) {

        String s = "A man, a plan, a canal: Panama";
        boolean ans = isPalindrome(s);
        System.out.println(ans);
    }

    private static boolean isPalindrome(String s) {

        s = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        return checkPalindrome(0, s.length() - 1, s);

    }

    private static boolean checkPalindrome(int start, int end, String s) {
        if (start > end) {
            return true;
        }

        if (s.charAt(start) != s.charAt(end)) {
            return false;
        }

        return checkPalindrome(start + 1, end - 1, s);
    }
}
