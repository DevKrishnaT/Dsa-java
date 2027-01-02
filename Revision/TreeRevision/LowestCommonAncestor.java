package Revision.TreeRevision;

public class LowestCommonAncestor {
    static void main(String[] args) {
        // Leaf nodes (bottom level)
        TreeNode node7 = new TreeNode(7);
        TreeNode node4 = new TreeNode(4);

// Level 3 nodes
        TreeNode node6 = new TreeNode(6);
        TreeNode node2 = new TreeNode(2, node7, node4);
        TreeNode node0 = new TreeNode(0);
        TreeNode node8 = new TreeNode(8);

// Level 2 nodes
        TreeNode node5 = new TreeNode(5, node6, node2);
        TreeNode node1 = new TreeNode(1, node0, node8);

// Root node
        TreeNode root = new TreeNode(3, node5, node1);


        TreeNode p = node5;
        TreeNode q = node4;

        TreeNode ans = lowestCommonAncestor(root, p, q);
        System.out.println(ans.val);
    }


    private static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) {
            return root;
        }

        return left != null ? left : right;
    }


}
