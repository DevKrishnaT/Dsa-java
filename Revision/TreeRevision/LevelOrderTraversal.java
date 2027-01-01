package Revision.TreeRevision;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class LevelOrderTraversal {
    static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        List<List<Integer>> ans = levelOrder(root);
        System.out.println(ans);

    }

    private static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        if (root == null) {
            return list;
        }

        Queue<TreeNode> que = new ArrayDeque<>();
        que.add(root);
        while (!que.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = que.size();

            for (int i = 0; i < size; i++) {

                TreeNode curr = que.poll();

                level.add(curr.val);

                if (curr.left != null) {
                    que.add(curr.left);
                }

                if (curr.right != null) {
                    que.add(curr.right);
                }
            }

            list.add(level);

        }
        return list;
    }
}
