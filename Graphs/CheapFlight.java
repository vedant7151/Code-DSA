import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class CheapFlight {
    public static class Pair {
        int node;
        int distance;
        int stop;
      

        public Pair(int distance, int node) {
            this.node = node;
            this.distance = distance;
           
        }


        public Pair(int stop, int node , int distance) {
            this.node = node;
            this.distance = distance;
            this.stop = stop;
        }
    }


    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {


        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < flights.length; i++) {
            adj.get(flights[i][0]).add(new Pair(flights[i][2], flights[i][1]));
        }
        Queue<Pair> q = new LinkedList<>();
        int distnce[] = new int[n];
        Arrays.fill(distnce, (int)1e9);
        distnce[src] = 0;
        q.add(new Pair(0,src, 0));
        while (!q.isEmpty()) {
            Pair it = q.peek();
            q.poll();
            int stops = it.stop;
            int node = it.node;
            int dist = it.distance;

            if (stops > k) {
                continue;
            }

            for(Pair auto : adj.get(node)){
                int adjnode = auto.node;
                int edgeWeight = auto.distance;

                if (dist + edgeWeight < distnce[adjnode] && stops <=k) {
                    distnce[adjnode] = dist + edgeWeight;
                    q.add(new Pair(stops+1, adjnode, dist + edgeWeight));
                }
            }
        }

        if (distnce[dst] == (int)1e9) {
            return -1;
        }
        

        return distnce[dst];
    }
}
