public class Diameterbinary {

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

    static int height(TreeNode root , int diameter[]) {
        if (root == null)
            return 0;

        // compute the height of left and right subtrees
        int lHeight = height(root.left ,diameter);
        int rHeight = height(root.right , diameter);
        diameter[0] = Math.max(diameter[0], lHeight+rHeight);

        return Math.max(lHeight, rHeight) + 1;
    }

    public static int diameterOfBinaryTree(TreeNode root) {
        int diameter[] = new int[1];

        height(root, diameter);
        return diameter[0];
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        System.out.println(diameterOfBinaryTree(root));

    }
}
