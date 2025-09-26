import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class CourseSchedule2 {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        if (prerequisites.length == 0) {
            int ans[] = new int[numCourses];
            for (int i = 0; i < ans.length; i++) {
                ans[i] = i;
            }
            return ans;
        }
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int res[] = new int[numCourses];

        // Create adjacency list of size numCourses
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // Build the graph
        for (int i = 0; i < prerequisites.length; i++) {
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        int cnt = 0;
        int[] indegree = new int[numCourses];

        // Calculate indegree
        for (int i = 0; i < numCourses; i++) {
            for (int it : adj.get(i)) {
                indegree[it]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        // Push all nodes with indegree 0
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        int j = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            cnt++;
            res[j++] = node;

            for (int it : adj.get(node)) {
                indegree[it]--;
                if (indegree[it] == 0) {
                    q.add(it);
                }
            }
        }

        if (cnt == numCourses) {
            return res;
        }

        else return new int[0];
    }
}
