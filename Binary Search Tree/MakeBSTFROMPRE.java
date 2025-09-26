public class MakeBSTFROMPRE {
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

    public static TreeNode bstFromPreorder(int[] preorder) {
        return BSTFromPreorder(preorder , Integer.MAX_VALUE , new int[]{0});
    }

    public static TreeNode BSTFromPreorder(int a[] , int bound , int i[]){
        if (i[0] == a.length || a[i[0]] > bound) {
            return null;
        }

        TreeNode root = new TreeNode(a[i[0]++]);
        root.left = BSTFromPreorder(a, root.val, i);
        root.right = BSTFromPreorder(a, bound, i);
        return root;
    }

    public static void main(String[] args) {
        
    }
}
