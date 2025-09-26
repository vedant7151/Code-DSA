import java.util.HashMap;

public class BTftomPOst {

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


    public static TreeNode buildTree(int[] inorder, int[] postorder) {
        if (inorder.length != postorder.length) {
            return null;
        }
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            hm.put(inorder[i], i);
        }

        return build(hm, inorder, 0, inorder.length-1, postorder, 0, postorder.length-1);
    }

    public static TreeNode build(HashMap<Integer, Integer> hm ,int []inorder , int is , int ie , int []postorder , int ps , int pe){
        
        if (ps > pe || is > ie) {
            return null;
        }

        TreeNode root = new TreeNode(postorder[pe]);
        int inRoot = hm.get(root.val);
        int numsLeft = inRoot - is;
        root.left = build(hm, inorder, is, inRoot-1, postorder, ps, ps+numsLeft-1);
        root.right = build(hm, inorder, inRoot+1, ie, postorder, ps+numsLeft, pe-1);
        return root;
    }

    public static void main(String[] args) {
        
    }
}
