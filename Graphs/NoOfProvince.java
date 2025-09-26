import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int findCircleNum(int[][] isConnected) {
        Set<Integer> visited = new HashSet<>();
        int provinces = 0;

        for (int i = 0; i < isConnected.length; i++) {
            if (!visited.contains(i)) {
                dfs(i, isConnected, visited);
                provinces++;
            }
        }

        return provinces;        
    }

    private void dfs(int city, int[][] isConnected, Set<Integer> visited) {
        visited.add(city);
        for (int cur = 0; cur < isConnected[city].length; cur++) {
            int connected = isConnected[city][cur];
            if (connected == 1 && !visited.contains(cur)) {
                dfs(cur, isConnected, visited);
            }
        }
    }    
}

public class NoOfProvince {

    public static void dfstraverse(int node , boolean vis[] , ArrayList<ArrayList<Integer>> adj ){
        vis[node] = true;
     

        for(int it:adj.get(node)){
            if (vis[it] == false) {
                dfstraverse(node, vis, adj);
            }
        }

    }

    public int findCircleNum(int[][] isConnected) {
        
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= isConnected.length; i++) {
            adj.add(new ArrayList<Integer>());
        }
        
        for (int i = 0; i < isConnected.length; i++) {
            for (int j = 0; j < isConnected.length; j++) {
                if (isConnected[i][j] == 1 && i!=j) {
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }

        boolean vis[] = new boolean[isConnected.length];
        int cnt =0;
        for (int i = 0; i < isConnected.length; i++) {
            cnt++;
            dfstraverse(i, vis, adj);
        }
        return cnt;
    }
    public static void main(String[] args) {
        
    }
}
