package Revision.TreeRevision;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class InvertTree {
    static void main(String[] args) {
        TreeNode root = new TreeNode(4,
                new TreeNode(2, new TreeNode(1), new TreeNode(3)),
                new TreeNode(7, new TreeNode(6), new TreeNode(9))
        );

        TreeNode ans = invertTree(root);
        TreeNode.printTree(root);

    }

    private static TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return root;
        }

        Queue<TreeNode> que = new ArrayDeque<>();
        que.add(root);
        while (!que.isEmpty()) {
            int size = que.size();
            for (int i = 0; i < size; i++) {
                TreeNode curr = que.poll();

                if (curr.left != null) {
                    que.add(curr.left);
                }

                if (curr.right != null) {
                    que.add(curr.right);
                }

                //swap
                TreeNode left = curr.left;
                curr.left = curr.right;
                curr.right = left;
            }

        }

        return root;
    }
}
