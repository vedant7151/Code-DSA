
import java.util.Stack;

public class recoverTree {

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

    public static Stack<TreeNode> findright(TreeNode root, Stack<TreeNode> st) {
        TreeNode curr = root.right;
        int target = root.val;

        while (curr != null) {
            if (curr.val < target) {
                st.push(curr);
            }

            if (curr.left != null) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return st;
    }

    public static Stack<TreeNode> findLeft(TreeNode root, Stack<TreeNode> st) {
        TreeNode curr = root.left;
        int target = root.val;

        while (curr != null) {
            if (curr.val > target) {
                st.push(curr);
            }

            if (curr.left != null) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return st;
    }

    public static void recoverTree(TreeNode root) {
        Stack<TreeNode> st = new Stack<>();

        if (root.right != null) {
            st = findright(root, st);
        }
        if (root.left != null) {
            st = findLeft(root, st);
        }
        
        

        if (st.size() == 1) {
            st.push(root);
        }

        TreeNode num1 = st.pop();
        TreeNode num2 = st.pop();

        int temp = num1.val;
        num1.val = num2.val;
        num2.val = temp;

    }

    public static void main(String[] args) {

    }
}
