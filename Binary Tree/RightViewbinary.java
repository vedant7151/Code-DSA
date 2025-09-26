import java.util.ArrayList;

import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;

public class RightViewbinary {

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

    public static class Pair {
        TreeNode node;
        int row;

        Pair(TreeNode _Node, int _row) {
            node = _Node;
            row = _row;
        }
    }

    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();

        Stack<Pair> st = new Stack<>();
        Map<Integer, Integer> mpp = new TreeMap<>();

        st.push(new Pair(root, 0));
        while (!st.isEmpty()) {
            Pair pq = st.pop();
            int rowCol = pq.row;
            TreeNode temp = pq.node;
            if (!mpp.containsKey(rowCol)) {
                mpp.put(rowCol, temp.val);
            }

            if (temp.left != null) {
                st.push(new Pair(temp.left, rowCol + 1));
            }

            if (temp.right != null) {
                st.push(new Pair(temp.right, rowCol + 1));
            }

        }

        for (Map.Entry<Integer, Integer> entry : mpp.entrySet()) {
            res.add(entry.getValue());
        }

        return res;
    }
}