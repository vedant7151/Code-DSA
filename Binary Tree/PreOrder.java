import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PreOrder {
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

    public static void IterativePreorder(TreeNode root){
        if (root == null) {
            return;
        }
        ArrayList<Integer> res = new ArrayList<>();
        Stack <TreeNode> st = new Stack<TreeNode>();
        st.add(root);

        while (!st.isEmpty()) {
            TreeNode rt = st.pop();
            res.add(rt.val);

            if (rt.right != null) {
                st.add(rt.right);
            }
            if (rt.left != null) {
                st.add(rt.left);
            }
        }
    }

    public List<Integer> preorder(TreeNode root , List<Integer> res) {
        if (root == null) {
            return null;
        }
        res.add(root.val);
        preorder(root.left , res);
        preorder(root.right , res);

        return null;
    }

    public List<Integer> preorderTraversal(TreeNode root) {
        ArrayList<Integer> res = new ArrayList<>();
        preorder(root, res);
        return res;
    }
    public static void main(String[] args) {

    }
}
