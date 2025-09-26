import java.util.ArrayList;
import java.util.Stack;

public class TopoSort {


    public static void dfs(int visited[] , int node ,Stack<Integer> st , ArrayList<ArrayList<Integer>> adj ){
        visited[node] = 1;

        for(int it: adj.get(node)){
            if (visited[it] == 0) {
                dfs(visited, it, st, adj);
            }
        }

        st.push(node);
    }
    
    public static void Topo(int V , ArrayList<ArrayList<Integer>> adj){
        int vis[] = new int[V];
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> res = new ArrayList<>();

        for (int i = 0; i < vis.length; i++) {
            if (vis[i] == 0) {
                dfs(vis, i, st, adj);
            }
        }

        while (!st.isEmpty()) {
            res.add(st.pop());
        }
    }
    public static void main(String[] args) {
        
    }
}
