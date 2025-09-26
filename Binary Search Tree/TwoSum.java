import java.util.List;

public class TwoSum {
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

    public List<Integer> inorder(TreeNode root , List<Integer> res) {

        if (root==null) {
            return null;
        }

        inorder(root.left, res);
        res.add(root.val);
        inorder(root.right, res);
        
        return res;
    }

    public static void main(String[] args) {
        
    }
}
