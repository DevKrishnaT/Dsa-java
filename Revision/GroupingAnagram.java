package Revision;

import java.lang.reflect.Array;
import java.util.*;

public class GroupingAnagram {
    static void main(String[] args) {
        String[] strs = new String[]{"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> ans = groupAnagrams(strs);
        System.out.println(ans);
    }

    private static List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(s);
        }

        List<List<String>> Anagarams = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            Anagarams.add(entry.getValue());
        }
        return Anagarams;
    }
}
