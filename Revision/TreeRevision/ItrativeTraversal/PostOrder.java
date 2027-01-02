package Revision.TreeRevision.ItrativeTraversal;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PostOrder {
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
        Stack<TreeNode> st = new Stack<>();
        TreeNode curr = root;
        List<Integer> resultList = new ArrayList<>();

        if (root == null) {
            return resultList;
        }
        TreeNode lastVisit = null;

        while (curr != null || !st.isEmpty()) {
            if (curr != null) {
                st.push(curr);
                curr = curr.left;
            } else {
                TreeNode peekNode = st.peek();
                if (peekNode.right != null && peekNode.right != lastVisit) {
                    curr = peekNode.right;
                } else {
                    resultList.add(peekNode.val);
                    lastVisit = st.pop();
                }
            }
        }
        return resultList;
    }
}
