

public class IdenticalTree {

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



    public static boolean isSameTree(TreeNode p, TreeNode q) {
        
        if ( p == null && q == null) {
            return true;
        }
        else if ((p == null && q!= null) || (p != null && q== null) ) {
            return false;
        }

        boolean status1 = false;
        boolean status2 = false;

        if (p.val == q.val) {
            status1 = isSameTree(p.left, q.left);
            status2 = isSameTree(p.right, q.right);
        }
        else{
            return false;
        }



        return status1 && status2;
    }
    public static void main(String[] args) {
        TreeNode root1 = new TreeNode(1);
        TreeNode root2 = new TreeNode(1);
        System.out.println(isSameTree(root1, root2));
    }
}
