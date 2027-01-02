package Revision.TreeRevision.ItrativeTraversal;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class InOrder {
    static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        List<Integer> ans = inOrder(root);
        System.out.println(ans);
    }

    private static List<Integer> inOrder(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();
        TreeNode curr = root;

        while (curr != null || !st.isEmpty()) {


            while (curr != null) {
                st.add(curr);
                curr = curr.left;
            }


            curr = st.pop();
            list.add(curr.val);

            curr = curr.right;
        }

        return list;
    }
}
