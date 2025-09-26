import java.util.LinkedList;
import java.util.Queue;

public class MaxWidth {
    public static class TreeNode {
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

    public static int widthOfBinaryTree(TreeNode root) {
        int width = 0;
        if (root == null) {
            return width;
        }
        Queue <TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            
        }
        return width;
    }
    public static void main(String[] args) {
        
    }
}
