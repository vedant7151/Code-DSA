import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Inorder {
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

    public static void IterativeInorder(TreeNode root){
        if (root == null) {
            return;
        }

        ArrayList<Integer> res = new ArrayList<>();
        Stack <TreeNode> st = new Stack<TreeNode>();
        TreeNode node = root;
        while (true) {
            if (node != null) {
                st.add(node);
                node = node.left;
            }
            else{
                if (st.isEmpty()) {
                    break;
                }
                node = st.pop();
                res.add(node.val);
                node = node.right;
            }
        }

    }


    public static List<Integer> inorder(TreeNode root , List<Integer> res) {

        if (root==null) {
            return null;
        }

        inorder(root.left, res);
        res.add(root.val);
        inorder(root.right, res);
        
        return res;
    }

    public List<Integer> inorderTraversal(TreeNode root) {
        ArrayList<Integer> res = new ArrayList<>();
        inorder(root, res);
        return res;
    }


    public static boolean findTarget(TreeNode root, int k) {
        List<Integer> res = new ArrayList<>();
        res = inorder(root, res);

        int l = 0;
        int r = res.size() -1;
        while (l< r) {
            
            if (res.get(l) + res.get(r) == k) {
                return true;
            }
            else if ( res.get(l) + res.get(r) > k ) {
                r--;
            }
            else{
                l++;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        
    }
}
