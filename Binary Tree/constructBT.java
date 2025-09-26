import java.util.HashMap;
import java.util.Map;

public class constructBT {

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

    //From inorder n preorder
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (inorder.length != preorder.length) {
            return null;
        }
        
        Map<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
             hm.put(inorder[i], i);
        }

        return build(preorder, 0, preorder.length -1, inorder, 0, inorder.length -1, hm);
    }

    public static TreeNode build(int []preorder , int preStart ,int preEnd,int inorder[] , int inStart, int inEnd, Map<Integer, Integer> inMap){

        if (preStart > preEnd || inStart > inEnd) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[0]);
        int inRoot = inMap.get(root.val);
        int numsLeft = inRoot - inStart;

        // Recursively build the left subtree
        root.left = build(preorder, preStart + 1, preStart + numsLeft,
                inorder, inStart, inRoot - 1, inMap);

        // Recursively build the right subtree
        root.right = build(preorder, preStart + numsLeft + 1, preEnd,
                inorder, inRoot + 1, inEnd, inMap);
        return root;
    }
}