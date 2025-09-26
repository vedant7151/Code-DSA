import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.TreeSet;

public class Dijkstra {
    // Used for singgle source shortest path
    // Not applicable for negative weight cycle

    public static class Pair {
        int node;
        int distance;

        public Pair(int distance, int node) {
            this.node = node;
            this.distance = distance;
        }
    }

    // Using Priority Queue
    // Time Complexity: O( E log(V) ), Where E = Number of edges and V = Number of Nodes.
    // Space Complexity: O( |E| + |V| ), Where E = Number of edges and V = Number of Nodes.

    public static void priorityQ(int V, ArrayList<ArrayList<ArrayList<Integer>>> adj, int S) {
        PriorityQueue<Pair> pq = new PriorityQueue<Pair>((x,y) -> x.distance - y.distance);
        
        int []dist = new int[V]; 
      
        // Initialising distTo list with a large number to
        // indicate the nodes are unvisited initially.
        // This list contains distance from source to the nodes.
        for(int i = 0;i<V;i++) dist[i] = (int)(1e9); 
        
        // Source initialised with dist=0.
        dist[S] = 0;
        pq.add(new Pair(0,S)); 
        
        // Now, pop the minimum distance node first from the min-heap
        // and traverse for all its adjacent nodes.
        while(pq.size() != 0) {
            int dis = pq.peek().distance; 
            int node = pq.peek().node; 
            pq.remove(); 
            
            // Check for all adjacent nodes of the popped out
            // element whether the prev dist is larger than current or not.
            for(int i = 0;i<adj.get(node).size();i++) {
                int edgeWeight = adj.get(node).get(i).get(1); 
                int adjNode = adj.get(node).get(i).get(0); 
                
                // If current distance is smaller,
                // push it into the queue.
                if(dis + edgeWeight < dist[adjNode]) {
                    dist[adjNode] = dis + edgeWeight; 
                    pq.add(new Pair(dist[adjNode], adjNode)); 
                }
            }
        }
    }



    //Using TreeSet
    public static int[] dijkstra(int V, ArrayList<ArrayList<ArrayList<Integer>>> adj, int S) {
        // TreeSet to store {dist, node} in ascending order of dist
        TreeSet<int[]> set = new TreeSet<>((a, b) -> {
            if (a[0] == b[0]) return a[1] - b[1];
            return a[0] - b[0];
        });

        int[] dist = new int[V];
        Arrays.fill(dist, (int)1e9);

        // source distance = 0
        dist[S] = 0;
        set.add(new int[]{0, S});

        while (!set.isEmpty()) {
            int[] top = set.pollFirst(); // smallest {dist, node}
            int dis = top[0];
            int node = top[1];

            // Explore adjacent nodes
            for (ArrayList<Integer> it : adj.get(node)) {
                int adjNode = it.get(0);
                int edgW = it.get(1);

                if (dis + edgW < dist[adjNode]) {
                    // Remove old entry if exists
                    if (dist[adjNode] != (int)1e9) {
                        set.remove(new int[]{dist[adjNode], adjNode});
                    }

                    // Update distance
                    dist[adjNode] = dis + edgW;
                    set.add(new int[]{dist[adjNode], adjNode});
                }
            }
        }

        return dist;
    }


    
}