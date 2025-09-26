import java.util.ArrayList;
import java.util.List;

public class SafeState {

    public static boolean dfsCheck(int node , int graph[][] , int vis[] , int pathVis[] , int checked[]){
        vis[node] = 1;
        pathVis[node] = 1;
        checked[node] = 0;

        for(int it:graph[node]){
            if (vis[it] == 0) {
                if (dfsCheck(it, graph, vis, pathVis, checked) == true) {
                return true;
            }
            }
            else if (pathVis[it] == 1) {
                return true;
            }
            

        }
        checked[node] = 1;
        pathVis[node] = 0;
        return false;
    }


    public List<Integer> eventualSafeNodes(int[][] graph) {
        ArrayList<Integer> safeNode = new ArrayList<>();
        int n = graph.length;
        int visited[] = new int[n];
        int checked[] = new int[n];
        int pathVisited[] = new int[n];


        for (int i = 0; i < pathVisited.length; i++) {
            if (visited[i] == 0) {
                dfsCheck(i, graph, visited, pathVisited, checked);
            }
        }

        for (int i = 0; i < pathVisited.length; i++) {
            if (checked[i]==1) {
                safeNode.add(i);
            }
        }

        return safeNode;
    }
    

    public static void main(String[] args) {
        
    }
}
