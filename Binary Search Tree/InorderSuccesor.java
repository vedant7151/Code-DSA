public class InorderSuccesor {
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

    public static int SUccessor(TreeNode root , int x){
        TreeNode curr = root;
        int success = -1;

        while (curr!= null) {
            if (curr.val <= x) {
                curr = curr.right;
            }
            else{
                success = curr.val;
                curr = curr.left;
            }
        }
        return success;
    }
}
