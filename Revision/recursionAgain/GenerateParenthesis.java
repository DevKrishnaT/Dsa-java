package Revision.recursionAgain;

import java.util.ArrayList;
import java.util.List;

public class GenerateParenthesis {
    static void main(String[] args) {
        int n = 9;
        List<String> ans = generateParenthesis(n);
        System.out.println(ans);
    }

    private static List<String> generateParenthesis(int n) {
        if (n <= 0) {
            return new ArrayList<>();
        }

        ArrayList<String> list = new ArrayList<>();
        formParenthesis(list, n, new StringBuilder(), 0, 0);
        return list;
    }

    private static void formParenthesis(ArrayList<String> list, int n, StringBuilder parenthesis, int open, int close) {
        if (parenthesis.length() == n * 2) {
            list.add(String.valueOf(parenthesis));
            return;
        }

        if (open < n) {
            parenthesis.append("(");
            formParenthesis(list, n, parenthesis, open + 1, close);
            parenthesis.deleteCharAt(parenthesis.length() - 1);
        }

        if (close < open) {
            parenthesis.append(')');
            formParenthesis(list, n, parenthesis, open, close + 1);
            parenthesis.deleteCharAt(parenthesis.length() - 1);
        }
    }
}
