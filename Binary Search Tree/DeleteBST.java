public class DeleteBST {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static TreeNode deleteLeaf(TreeNode root , int key){
        TreeNode curr = root;
        
        while (curr!= null) {
            if (key == curr.left.val) {
                curr.left = null;
                break;
            }
            if (key == curr.right.val) {
                curr.right = null;
                break;
            }
            if (key > curr.val) {
                curr = curr.right;
            }
            else{
                curr = curr.left;
            }
        }
        return curr;
    }


    public static TreeNode findSmallest(TreeNode root){
        TreeNode curr = root;
        TreeNode res = null;
        int small = root.val;

        while (curr != null) {
            if (curr.val <= small) {
                small = curr.val;
                res = curr;
            }
            if (curr.left != null) {
                curr = curr.left;
            }
            else{
                curr = curr.right;
            }
        }

        return res;
    }

    public static TreeNode searchKey(TreeNode root, int key) {
        if (root == null) {
            return root;
        }

        TreeNode curr = root;
        
        while (curr != null ) {
            if ( key == curr.val) {
                return curr;
            }
            if (key > curr.val) {
                curr = curr.right;
            }
            else{
                curr = curr.left;
            }
        }

        return null;
    }

    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        TreeNode target = searchKey(root, key);
        if (target == null) {
            return root;
        }

        if (target.left == null && target.right == null) {
            return deleteLeaf(root, key);
        }

        TreeNode temp = findSmallest(target.right);

        int a = temp.val;
        temp.val = target.val;
        target.val = a;

        return deleteLeaf(target, key);
    }

    public static void main(String[] args) {

    }
}
