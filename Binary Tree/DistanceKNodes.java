import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class DistanceKNodes {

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

    public static void markParents(TreeNode root , Map<TreeNode , TreeNode> parent_track ,TreeNode target){
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            if (current.left != null) {
                parent_track.put(current.left, current);
                queue.offer(current.left);
            }

            if (current.right != null) {
                parent_track.put(current.right, current);
                queue.offer(current.right);
            }
        }
    }
    
    public static List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        ArrayList<Integer> res = new ArrayList<>();
        Map<TreeNode , TreeNode> parent_track = new HashMap<>();

        markParents(root, parent_track, target);

        Map <TreeNode , Boolean> visited = new HashMap<>();
        Queue<TreeNode> que = new LinkedList<TreeNode>();
        que.offer(target);
        visited.put(target, true);
        int curr_level = 0;

        while (!que.isEmpty()) {
            int size  = que.size();
            if (curr_level == k) {
                break;
            }

            curr_level++;
            for (int i = 0; i < size; i++) {
                TreeNode current = que.poll();
                if (current.left != null && visited.get(current.left) == null) {
                    que.offer(current.left);
                    visited.put(current.left, true);
                }

                if (current.right != null && visited.get(current.right) == null) {
                    que.offer(current.right);
                    visited.put(current.right, true);
                }

                if (parent_track.get(current) != null && visited.get(parent_track.get(current)) == null) {
                    que.offer(parent_track.get(current));
                    visited.put(parent_track.get(current), true);
                }
            }
        }

        while (!que.isEmpty()) {
            TreeNode current = que.poll();
            res.add(current.val);
        }

        return res;
    }

    public static void main(String[] args) {
        
    }
}
