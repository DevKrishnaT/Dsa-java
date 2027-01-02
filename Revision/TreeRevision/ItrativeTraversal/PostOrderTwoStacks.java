package Revision.TreeRevision.ItrativeTraversal;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PostOrderTwoStacks {
    static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        List<Integer> ans = postOrder(root);
        System.out.println(ans);
    }

    private static List<Integer> postOrder(TreeNode root) {
        Stack<TreeNode> st1 = new Stack<>();
        Stack<TreeNode> st2 = new Stack<>();
        List<Integer> list = new ArrayList<>();
        if (root == null) {
            return list;
        }
        st1.push(root);

        while (!st1.isEmpty()) {
            TreeNode curr = st1.pop();
            st2.add(curr);
            if (curr.left != null) st1.add(curr.left);
            if (curr.right != null) st1.add(curr.right);

        }

        while (!st2.isEmpty()) {
            list.add(st2.pop().val);
        }

        return list;


    }
}
