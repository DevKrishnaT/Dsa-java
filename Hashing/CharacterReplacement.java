package Hashing;

import java.util.HashSet;

public class CharacterReplacement {
    static void main(String[] args) {
        String s = "ABAB";
        int k = 2;
        int ans = charecterReplacement(s, k);
        System.out.println(ans);
    }

    private static int charecterReplacement(String s, int k) {
        char[] freq = new char[26];
        int maxFreq = 0;
        int max = 0;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, freq[s.charAt(right) - 'A']);
            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            max = Math.max(max, right - left + 1);
        }

        return max;

    }
}
