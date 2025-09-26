import java.util.LinkedList;
import java.util.Queue;

public class FLoodFill {
    public static class Pair {
        int row;
        int col;
        Pair(int row,int col){
            this.col = col;
            this.row = row;
        }
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if (image[sr][sc] == color) {
            return image;
        }
        int n = image.length;
        int m = image[0].length;
        int drow[] = {-1,0,1,0};
        int dcol[] = {0,1,0,-1};
        int prevColor = image[sr][sc];
        Queue<Pair> q = new LinkedList<>();
        image[sr][sc] = color;

        q.add( new Pair(sr , sc));

        while (!q.isEmpty()) {
            int row = q.peek().row;
            int col = q.peek().col;
            q.poll();

            for(int i = 0;i<4;i++){
                int nrow = row + drow[i];
                int ncol = col + dcol[i];
                if (nrow >= 0 && nrow < n && ncol>=0 && ncol < m && image[nrow][ncol] == prevColor) {
                    image[nrow][ncol] =color;
                    q.add(new Pair(nrow, ncol));
                }
            }

        }
        
        return image;
        
    }
}
