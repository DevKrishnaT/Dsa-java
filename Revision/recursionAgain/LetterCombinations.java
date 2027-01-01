package Revision.recursionAgain;

import java.util.ArrayList;
import java.util.List;

public class LetterCombinations {
    static void main(String[] args) {
        String digits = "23";
        List<String> ans = letterCombination(digits);
        System.out.println(ans);
    }

    private static List<String> letterCombination(String digits) {
        if (digits.isEmpty()) {
            return new ArrayList<>();
        }

        String[] map = {
                "",
                "",
                "abc",
                "def",
                "ghi",
                "jkl",
                "mno",
                "pqrs",
                "tuv",
                "wxyz"
        };

        ArrayList<String> list = new ArrayList<>();
        formCombination(digits, list, new StringBuilder(), 0, map);
        return list;
    }

    private static void formCombination(String digits, ArrayList<String> list, StringBuilder combinations, int i, String[] map) {
        if (combinations.length() == digits.length()) {
            list.add(String.valueOf(combinations));
            return;
        }

        String latter = map[digits.charAt(i) - '0'];


        for (char c : latter.toCharArray()) {
            combinations.append(c);
            formCombination(digits, list, combinations, i + 1, map);
            combinations.deleteCharAt(combinations.length() - 1);
        }


    }
}
