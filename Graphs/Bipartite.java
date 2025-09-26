import java.util.Arrays;

public class Bipartite {
    public static boolean dfs(int node , int col , int []color , int adj[][]){
        color[node] = col;

        for (int it: adj[node]) {
            if (color[it] == -1) {
                if (dfs(it, 1-col, color, adj) == false) {
                    return false;
                }
                
            }
            else if (color[it] == col) {
                    return false;
                }
        }

        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int color[] = new int[n];
        Arrays.fill(color, -1);
        for (int i = 0; i < color.length; i++) {
            if (color[i] == -1) {
                if (dfs(i, 0, color, graph) == false) {
                    return false;
                }
            }
        }
     return true;   
    }
    public static void main(String[] args) {
    }
}
