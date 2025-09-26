import java.util.PriorityQueue;

public class minEffort {

    public static class Pair {
        int difference;
        int row;
        int col;
        Pair(int row, int col , int difference){
            this.row = row;
            this.col= col;
            this.difference = difference;
        }
    }

    public int minimumEffortPath(int[][] heights) {
        
        int n = heights.length;
        int m = heights[0].length;
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.difference, b.difference));

        int dist[][] = new int[n][m];
        for (int i = 0; i < dist.length; i++) {
            for (int j = 0; j < dist[0].length; j++) {
                dist[i][j] = (int) 1e9;
            }
        }

        dist[0][0] = 0;
        int drow[] = {-1,0,1,0};
        int dcol[] = {0,1,0,-1}; 
        pq.add(new Pair(0,0,0));

        while (!pq.isEmpty()) {
            int row = pq.peek().row;
            int col = pq.peek().col;
            int difference = pq.peek().difference;
            pq.remove();

            // If we pop the destination, this is the minimum effort
            if (row == n-1 && col == m-1) {
                return difference;
            }

            for (int i = 0; i < dcol.length; i++) {
                int nr = row + drow[i];
                int nc = col + dcol[i];

                if (nr >=0 && nr < n && nc >=0 && nc < m) {
                    int currDifference = Math.max(Math.abs(heights[row][col] - heights[nr][nc]), difference);

                    if (currDifference < dist[nr][nc]) {
                        dist[nr][nc] = currDifference;
                        pq.add(new Pair(nr, nc, currDifference));
                    }
                }
            }
        }

        return 0;
    }
}