public class Symmetric {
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

    public static boolean CheckSymmetry(TreeNode p , TreeNode q){
        if ( p == null && q == null) {
            return true;
        }
        else if ((p == null && q!= null) || (p != null && q== null) ) {
            return false;
        }
        boolean status1 = false;
        boolean status2 = false;

        if (p.val == q.val) {
            status1 = CheckSymmetry(p.left, q.right);
            status2 = CheckSymmetry(p.right, q.left);
        }
        else{
            return false;
        }


        return status1 && status2;
    }


    public boolean isSymmetric(TreeNode root) {

        return CheckSymmetry(root.left, root.right);
    }

    public static void main(String[] args) {
        
    }
}
