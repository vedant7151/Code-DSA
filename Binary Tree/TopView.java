import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

public class TopView {

    public static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static class Pair {
        TreeNode node;
        int height;

        Pair(TreeNode _node, int _height) {
            node = _node;
            height = _height;
        }

    }

    public static List<Integer> getTopView(TreeNode root) {
    List<Integer> res = new ArrayList<>();
    if (root == null) {
        return res;
    }

    Map<Integer , Integer> mpp = new TreeMap<>();
    Queue<Pair> q = new LinkedList<>();
    q.offer(new Pair(root, 0));

    while (!q.isEmpty()) {
        Pair pq = q.poll();
        int hd = pq.height;
        TreeNode curr = pq.node;

        if (!mpp.containsKey(hd)) {
            mpp.put(hd, curr.data);
        }
        if (curr.left != null) {
            q.add(new Pair(curr.left, hd - 1));
        }
        if (curr.right != null) {
            q.add(new Pair(curr.right, hd + 1));
        }
    }

    for (Map.Entry<Integer, Integer> entry : mpp.entrySet()) {
        res.add(entry.getValue());
    }
    return res;
    }

    public static void main(String[] args) {

    }
}