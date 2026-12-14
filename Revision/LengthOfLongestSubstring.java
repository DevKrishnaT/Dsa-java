package Revision;

import java.util.HashSet;

public class LengthOfLongestSubstring {
    static void main(String[] args) {
        String s = "abcabcbb";
        int ans = lengthOfLongestSubstring(s);
        System.out.println(ans);
    }

    public static int lengthOfLongestSubstring(String s) {
        int left = 0;
        int max = 0;
        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {


            while (set.contains(s.charAt(i))) {
                set.remove(s.charAt(left));
                left++;
            }

            max = Math.max(max, (i - left) + 1);
            set.add(s.charAt(i));

        }
        return max;
    }
}
