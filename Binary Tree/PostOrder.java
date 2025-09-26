import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PostOrder {

    public class TreeNode {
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


    //Using 2 stack
    public static void IterativePostorder2stack(TreeNode root){
        if (root == null) {
            return;
        }


        ArrayList<Integer> res = new ArrayList<>();
        Stack <TreeNode> st1 = new Stack<TreeNode>();
        Stack <TreeNode> st2 = new Stack<TreeNode>();
        TreeNode node = root;
        st1.add(node);
      while (!st1.isEmpty()) {
        node = st1.pop();
        st2.push(node);
        if (root.left != null) {
            st1.push(node.left);
        }
        if (root.right != null) {
            st1.push(node.right);
        }
      }

      while (!st2.isEmpty()) {
        res.add(st2.pop().val);
      }

    }


    //using 1 stack
    public static void IterativePostorder1stack(TreeNode root){
        if (root == null) {
            return;
        }


        ArrayList<Integer> res = new ArrayList<>();
        Stack <TreeNode> st1 = new Stack<TreeNode>();
        TreeNode node = root;
        st1.add(node);

        while (!st1.isEmpty() || node != null) {
            if (node != null) {
                st1.push(node);
                node = node.left;
            }
            else{
                TreeNode temp = st1.pop().right;
                if (temp == null) {
                    temp = st1.peek();
                    st1.pop();
                    res.add(temp.val);
                    while (!st1.isEmpty() &&  temp == st1.peek().right) {
                        temp = st1.pop();
                        res.add(temp.val);
                    }
                }
                else{
                    node = temp;
                }
            }
        }
    }

    public List<Integer> postorder(TreeNode root , List<Integer> res) {
         if (root == null) {
            return null;
        }
        postorder(root.left, res);
        postorder(root.right, res);
        res.add(root.val);
        return res;
    }

    public List<Integer> postorderTraversal(TreeNode root) {
        ArrayList<Integer> res = new ArrayList<>();
        postorder(root, res);
        return res;
    }

    public static void main(String[] args) {
        
    }
}
