package Hashing;

public class PermutationInString {
    static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";
        boolean ans = checkInclusion(s1, s2);
        System.out.println(ans);
    }

    private static boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] freq = new int[26];
        int nonZeros = 0;
        for (char c : s1.toCharArray()) {

            if (freq[c - 'a'] == 0) {
                nonZeros++;
                freq[c - 'a']++;
            }
        }

        int left = 0;
        for (int right = 0; right < s2.length(); right++) {
            int indx = s2.charAt(right) - 'a';
            if (freq[indx] == 1) {
                nonZeros--;
            } else if (freq[indx] == 0) {
                nonZeros++;
            }

            freq[indx]--;

            while (right - left + 1 >= s1.length()) {
                if (nonZeros == 0) {
                    return true;
                }
                int index = s2.charAt(left) - 'a';
                if (freq[index] == 0) {
                    nonZeros++;
                } else if (freq[index] == -1) {
                    nonZeros--;
                }
                freq[index]++;

                left++;

            }


        }
        return false;

    }
}
