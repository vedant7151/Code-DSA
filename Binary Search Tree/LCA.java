

public class LCA {
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }
        int curr = root.val;

        if (p.val < curr && q.val < curr) {
            return lowestCommonAncestor(root.left, p, q);
        }

        if (p.val > curr && q.val > curr) {
            return lowestCommonAncestor(root.right, p, q);
        }
        
        return root;
    }
    public static void main(String[] args) {
        
    }
}
