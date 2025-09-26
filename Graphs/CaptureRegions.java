import java.util.Arrays;

public class CaptureRegions {

    public void dfs(char[][] board,int row , int col , int drow[] , int dcol[] ,int visited[][] ){
        visited[row][col] = 1;

        for (int i = 0; i < 4; i++) {
            int nrow = row + drow[i];
            int ncol = col + dcol[i];

            if (nrow >= 0 && nrow< visited.length && ncol>=0 && ncol < visited[0].length && visited[nrow][ncol] == 0 && board[nrow][ncol] == '0') {
                dfs(board, nrow, ncol, drow, dcol, visited);
            }
        }
    }

    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        int visited[][] = new int[n][m];
       
        int drow[] = {-1,0,1,0};
        int dcol[] = {0,1,0,-1};

        //0th row
        for (int i = 0; i < visited[0].length; i++) {
            if (board[0][i] == '0' && visited[0][i] == 0) {
               dfs(board, 0, i, drow, dcol, visited);
            }

            if (board[n-1][i] == '0' && visited[n-1][i] == 0) {
               dfs(board, n-1, i, drow, dcol, visited);
            }
        }

        //1st col
        for (int i = 0; i < visited.length; i++) {
            if (board[i][0] == '0' && visited[i][0] == 0) {
                dfs(board, i, 0, drow, dcol, visited);
            }

            if (board[i][m-1] == '0' && visited[i][m-1] == 0) {
               dfs(board, i, m-1, drow, dcol, visited);
            }
        }

   

        for (int i = 0; i < visited.length; i++) {
            for (int j = 0; j < visited[0].length; j++) {
                if (board[i][j] == '0' && visited[i][j] == 0) {
                    board[i][j] = 'X';
                }
            }
        }

    }
}
