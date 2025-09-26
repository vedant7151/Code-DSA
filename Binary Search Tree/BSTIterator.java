import java.util.Stack;

public  class BSTIterator {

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

    Stack<TreeNode> stack = new Stack<TreeNode>();

    public BSTIterator(TreeNode root) {
        add(root);
    }
    
    public  int next() {
        TreeNode curr = stack.pop();
        add(curr.right);
        return curr.val;
    }
    
    public  boolean hasNext() {
        return !stack.isEmpty();
    }

    public void add(TreeNode root){
        if (root == null) {
            return;
        }

        TreeNode curr = root;
        while (curr!= null) {
            stack.add(curr);
            if (curr.left != null) {
                curr = curr.left;
            }
            
        }
    }

    public static void main(String[] args) {
        
    }
}
