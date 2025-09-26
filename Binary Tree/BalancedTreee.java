import java.util.LinkedList;
import java.util.Queue;

public class BalancedTreee {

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

    public static int dfsheight(TreeNode root){
        if (root == null) {
            return 0;
        }

        int lHeight = dfsheight(root.left);
        if (lHeight == -1) {
            return -1;
        }

        int rHeight = dfsheight(root.right);
        if (rHeight == -1) {
            return -1;
        }

        if (Math.abs(rHeight -lHeight) > 1) {
            return -1;
        }

        return Math.max(lHeight, rHeight) +1;
    }

    public boolean isBalanced(TreeNode root) {
        if (root == null) {
            return true;
        }

        return dfsheight(root) !=-1;
    }

    public static void main(String[] args) {
        
    }
}