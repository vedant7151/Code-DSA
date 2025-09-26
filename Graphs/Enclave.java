public class Enclave {

    public static void dfs(int[][] grid, int row , int col , int drow[] , int dcol[] ,int visited[][]){
        visited[row][col] = 1;

        for (int i = 0; i < 4; i++) {
            int nrow = row + drow[i];
            int ncol = col + dcol[i];

            if (nrow >= 0 && nrow< visited.length && ncol>=0 && ncol < visited[0].length && visited[nrow][ncol] == 0 && grid[nrow][ncol] == 1) {
                dfs(grid, nrow, ncol, drow, dcol, visited);
            }
        }
    }
    
    public int numEnclaves(int[][] grid) {
        int cnt = 0;
        int n = grid.length;
        int m = grid[0].length;
        int visited[][] = new int[n][m];
        int drow[] = {-1,0,1,0};
        int dcol[] = {0,1,0,-1};

        for (int i = 0; i < grid[0].length; i++) {
            if (grid[0][i] == 1 && visited[0][i] == 0) {
                dfs(grid, 0, i, drow, dcol, visited);
            }

            if (grid[n-1][i] == 1 && visited[n-1][i] == 0) {
                dfs(grid, n-1, i, drow, dcol, visited);
            }
        }

        for (int i = 0; i < grid.length; i++) {
            if (grid[i][0] == 1 && visited[i][0]==0) {
                dfs(grid, i, 0, drow, dcol, visited);
            }

            if (grid[i][0] == 1 && visited[i][0]==0) {
                dfs(grid, i, m-1, drow, dcol, visited);
            }
        }

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                
                if (grid[i][j] == 1 && visited[i][j] == 0) {
                    cnt++;
                }
            }
        }
        return cnt;
    }
}
