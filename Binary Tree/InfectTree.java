import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class InfectTree {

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

    

    public static TreeNode find_parent(HashMap<TreeNode, TreeNode> parent, TreeNode root, int start) {
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode target = null;
        q.add(root);

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();

            if (curr.val == start) {
                target = curr;
            }

            if (curr.left != null) {
                parent.put(curr.left, curr);
                q.add(curr.left);
            }

            if (curr.right != null) {
                parent.put(curr.right, curr);
                q.add(curr.right);
            }

        }

        return target;

    }

    public static int calculateTime(TreeNode root , TreeNode startNode,HashMap<TreeNode, TreeNode> parent){
        int time = 0;

        return time;
    }

    public int amountOfTime(TreeNode root, int start) {
        int time = 0;
        HashMap<TreeNode, TreeNode> parent = new HashMap<>();
        TreeNode startNode = find_parent(parent, root, start);
        
        HashMap<TreeNode , Boolean> visited = new HashMap<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(startNode);
        visited.put(startNode, true);
        
        while (!q.isEmpty()) {
            int size = q.size();
            int flag = 0;
            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                if (curr.left != null && visited.get(curr.left) == null) {
                    flag = 1;
                    visited.put(curr.left, true);
                    q.add(curr.left);
                }

                if (curr.right != null && visited.get(curr.right) == null) {
                    flag = 1;
                    visited.put(curr.right, true);
                    q.add(curr.right);
                }

                if (parent.get(curr) != null && visited.get(parent.get(curr)) == null) {
                    flag = 1;
                    visited.put(parent.get(curr), true);
                    q.add(parent.get(curr));
                }

            }

            if (flag == 1) {
                time++;
            }
        }
        return time;
    }

    public static void main(String[] args) {

    }
}
