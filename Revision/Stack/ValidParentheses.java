package Revision.Stack;

import java.util.Stack;

public class ValidParentheses {
    static void main(String[] args) {
        String s = "()[]{}";
        boolean ans = isValid(s);
        System.out.println(ans);
    }

    private static boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        for (char c : s.toCharArray()) {

            if (c == ')' || c == '}' || c == ']') {
                if (st.isEmpty()) {
                    return false;
                }

                char popped = st.pop();
                if (c == ')' && popped != '(') return false;
                if (c == '}' && popped != '{') return false;
                if (c == ']' && popped != '[') return false;
            } else {
                st.push(c);
            }
        }
        return true;
    }
}
