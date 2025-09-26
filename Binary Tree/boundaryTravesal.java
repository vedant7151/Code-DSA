import java.util.ArrayList;
import java.util.List;

public class boundaryTravesal {
    public static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int data) {
            this.data = data;
        }

        TreeNode(int data, TreeNode left, TreeNode right) {
            this.data = data;
            this.left = left;
            this.right = right;
        }
    }

    public static boolean isleaf(TreeNode root){
        return root.left==null && root.right == null;
    }

    public static List<Integer> leftSubTree(TreeNode root , List <Integer> res) {
        TreeNode curr = root;

        while (curr != null) {
            if (!isleaf(root)) {
                res.add(curr.data);
            }

            if (root.left != null) {
                root =root.left;
            }
            else{
                root = root.right;
            }
        }

        
        return res;
    }
    public static List<Integer> leafnode(TreeNode root , List <Integer> res) {
        if (isleaf(root)) {
            res.add(root.data);
            return res;
        }
        if (root.left != null) {
            leafnode(root.left, res);
        }
        if (root.right != null) {
            leafnode(root.right, res);
        }


        return res;
    }
    public static List<Integer> rightSubTree(TreeNode root , List <Integer> res) {
        List<Integer> temp = new ArrayList<>();
        TreeNode curr = root;
        while (curr != null) {
            if (!isleaf(root)) {
                temp.add(curr.data);
            }

            if (root.right != null) {
                root = root.right;
            }
            else{
                root = root.left;
            }
        }

        for (int i = temp.size() -1; i >= 0; i--) {
            res.add(temp.get(i));
        }
        return res;
    }



    public static List<Integer> boundary(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) {
            return res;
        }

        if (!isleaf(root)) {
            res.add(root.data);
        }

       res = leftSubTree(root.left ,res);
       res = leafnode(root, res);
       res = rightSubTree(root, res);

        return res;
    }
    public static void main(String[] args) {
        
    }
}
