package Revision.Stack;

import java.util.Stack;

public class EvalRPN {
    static void main(String[] args) {
        String[] tokens = new String[]{"2", "1", "+", "3", "*"};
        int ans = evalRPN(tokens);
        System.out.println(ans);
    }

    private static int evalRPN(String[] tokens) {

        Stack<Integer> st = new Stack<>();

        for (String s : tokens) {
            if (s.equals("+") || s.equals("-") || s.equals("/") || s.equals("*")) {
                int sec = st.pop();
                int first = st.pop();

                if (s.equals("+")) {
                    st.push(first + sec);
                } else if (s.equals("-")) {
                    st.push(first - sec);
                } else if (s.equals("/")) {
                    st.push(first / sec);
                } else {
                    st.push(first * sec);
                }

            } else {
                st.push(Integer.parseInt(s));
            }
        }

        return st.pop();

    }
}
