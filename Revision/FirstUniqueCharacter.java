package Revision;

public class FirstUniqueCharacter {
    static void main(String[] args) {
        String s = "leetcode";
        int ans = firstUniqChar(s);
    }

    private static int firstUniqChar(String s) {
        int[] arr = new int[26];
        for (char c : s.toCharArray()) {
            arr[c - 'a']++;
        }

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);

            if (arr[curr - 'a'] == 1) return i;
        }

        return -1;
    }
}
