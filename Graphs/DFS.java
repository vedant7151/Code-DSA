import java.util.ArrayList;


public class DFS {
    public static void dfstraverse(int node , boolean vis[] , ArrayList<ArrayList<Integer>> adj , ArrayList<Integer> ls){
        vis[node] = true;
        ls.add(node);

        for(int it:adj.get(node)){
            if (vis[it] == false) {
                dfstraverse(node, vis, adj, ls);
            }
        }

    }
    public ArrayList<Integer> dfsGraph(int v , ArrayList<ArrayList<Integer>> adj){
        ArrayList<Integer> dfs = new ArrayList<>();
        boolean vis[] = new boolean[v+1];
        vis[0] = true;
        dfstraverse(0, vis, adj, dfs);
        return dfs;
    }

    public static void main(String[] args) {
        
    }
}
