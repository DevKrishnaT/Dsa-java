package Revision.MonotonicStack;

import java.util.HashMap;
import java.util.Stack;

public class StockSpanner {
    HashMap<Integer, Integer> map;
    Stack<Integer> st;

    public StockSpanner() {
        map = new HashMap<>();
        st = new Stack<>();

    }

    public int next(int price) {
        int pos = 1;
        while (!st.isEmpty() && st.peek() < price) {
            pos += map.get(st.pop());

        }
        st.push(price);
        map.put(price, pos);
        return pos;
    }
}
