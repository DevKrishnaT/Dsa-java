package Revision.TreeRevision.ItrativeTraversal;


import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PreOrder {
    static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        List<Integer> ans = preOrder(root);
        System.out.println(ans);
    }

    private static List<Integer> preOrder(TreeNode root) {

        List<Integer> list = new ArrayList<>();
        if (root == null) return list;

        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        while (!st.isEmpty()) {
            TreeNode curr = st.pop();

            list.add(curr.val);

            if (curr.right != null) {
                st.add(curr.right);
            }

            if (curr.left != null) {
                st.add(curr.left);

            }

        }


        return list;
    }
}
