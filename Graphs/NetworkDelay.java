import java.util.ArrayList;
import java.util.PriorityQueue;

public class NetworkDelay {

    public static class Pair {
        int node;
        int distance;

        public Pair(int distance, int node) {
            this.node = node;
            this.distance = distance;
        }
    }

    public int networkDelayTime(int[][] times, int n, int k) {
        int m = times.length;
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i< m ;i++){
            adj.get(i).add(new Pair(times[i][2], times[i][1]));
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((x, y) -> x.distance - y.distance);

        int dist[] = new int[n-1];
        
        for (int i = 0; i < dist.length; i++) {
            dist[i] = (int) 1e9;
        }

        dist[k] = 0;
        pq.add(new Pair(0, k));
        while (!pq.isEmpty()) {
            int dis = pq.peek().distance;
            int node = pq.peek().node;
            pq.poll();

            for(Pair it : adj.get(node)){
                int adjNode = it.node;
                int edgeWeight = it.distance;

                if (dis + edgeWeight < dist[adjNode]) {
                    dist[adjNode] = dis + edgeWeight;
                    pq.add(new Pair(dis+edgeWeight, adjNode));
                }
            }

        }
        int ans = -1;
        for (int i = 0; i < dist.length; i++) {
            if (dist[i] == (int)1e9) {
                return -1;
            }
            else{
                ans = Math.max(ans, dist[i]);
            }
        }
        return ans;    
    }
}