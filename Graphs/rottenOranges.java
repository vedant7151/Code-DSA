import java.util.LinkedList;
import java.util.Queue;

public class rottenOranges {
    public static class Pair {
        int row;
        int col;
        int tm;
        Pair(int row,int col,int tm){
            this.tm = tm;
            this.col = col;
            this.row = row;
        }
    }
    public static int orangesRotting(int grid[][]){
        
        int n = grid.length;
        int m = grid[0].length;

        Queue<Pair> q = new LinkedList<>();
        int visited[][] = new int[n][m];
        int cntFresh = 0;
        int cnt = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    visited[i][j] = 1;
                    q.add(new Pair(i, j, 0));
                }
                else{
                    visited[i][j] = 0;
                }

                if (grid[i][j] == 1) {
                    cntFresh++;
                }
            }
        }

        int tm = 0;
        int drow[] = {-1,0,1,0};
        int dcol[] = {0,1,0,-1};

        while (!q.isEmpty()) {
            int row = q.poll().row;
            int col = q.poll().col;
            int t = q.poll().tm;
            tm = Math.max(tm, t);
            for(int i = 0;i<4;i++){
                int nrow = row + drow[i];
                int ncol = col + dcol[i];

                if (nrow >= 0 && nrow < n && ncol>=0 && ncol < m && visited[row][col] == 0 && grid[nrow][ncol] == 1 ) {
                    q.add(new Pair(nrow, ncol, t + 1));
                    visited[row][col] = 1;
                    cnt++;
                }
            }
        }

        if (cnt != cntFresh) {
            return -1;
        }

        return tm;
    }
    public static void main(String[] args) {
        
    }
}
