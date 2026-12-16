package Revision;

import java.util.HashMap;

public class MinimumWindowSubstring {
    static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        String ans = minWindow(s, t);
    }

    private static String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }

        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int start = -1;
        int toClear = map.size();
        int size = Integer.MAX_VALUE;
        HashMap<Character, Integer> collection = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {
            char curr = s.charAt(right);
            collection.put(curr, collection.getOrDefault(curr, 0) + 1);

            if (map.containsKey(curr) && map.get(curr).intValue() == collection.get(curr).intValue()) {
                toClear--;
            }

            while (toClear <= 0) {
                if ((right - left + 1) < size) {
                    size = right - left + 1;
                    start = left;
                }
                char remove = s.charAt(left);

                collection.put(remove, collection.get(remove) - 1);
                if (map.containsKey(remove) && collection.get(remove) < map.get(remove)) {
                    toClear++;
                }
                left++;
            }


        }
        return start == -1 ? "" : s.substring(start, start + size);
    }

}
