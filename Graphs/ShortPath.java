import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;




public class ShortPath {

    public static class Pair {
        int node;
        int distance;

        public Pair(int distance, int node) {
            this.node = node;
            this.distance = distance;
        }
    }

    //For undirected with weight 1 graph
    public static void undirected(){
int n=9 ;
        int m=10;
        int[][] edge = {{0,1},{0,3},{3,4},{4,5},{5,6},{1,2},{2,6},{6,7},{7,8},{6,8}};
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            adj.get(edge[i][0]).add(edge[i][1]);
            adj.get(edge[i][1]).add(edge[i][0]);
        }

        int dist[] = new int[n];

        for (int i = 0; i < dist.length; i++) {
            dist[i] = (int) 1e9;
        }

        int src = 0;
        dist[src] = 0;
        Queue<Integer> q = new LinkedList<>();
        q.add(src); 

        while (!q.isEmpty()) {
            int node = q.peek();
            q.remove();

            for (int it : adj.get(node)) {
                if (dist[node] + 1 < dist[it]) {
                    dist[it] = dist[node] + 1;
                    q.add(it);
                }
            }
        }

        for (int i = 0; i < dist.length; i++) {
            if (dist[i] == (int)1e9) {
                dist[i] = -1;
            }
        }

    }
 

    //For Directed Acyclic Graph
    public static void DAG(){
        int n = 6, m = 7;
    int[][] edge = {{0,1,2},{0,4,1},{4,5,4},{4,2,2},{1,2,3},{2,3,6},{5,3,1}};

    ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            adj.get(edge[i][0]).add(edge[i][1]);
        }

        int dist[] = new int[n];

        for (int i = 0; i < dist.length; i++) {
            dist[i] = (int) 1e9;
        }

        int src = 0;
        dist[src] = 0;

         int indegree[] = new int[n];
        for (int i = 0; i < n; i++) {
            for(int it: adj.get(i)){
                indegree[it] ++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i <n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        while (!q.isEmpty()) {
            int node = q.peek();
            q.remove();

            for (int it: adj.get(node)) {

                int weight = 1;
                    for (int k = 0; k < edge.length; k++) {
                        if (edge[k][0] == node && edge[k][1] == it) {
                            weight = edge[k][2];
                            break;
                        }
                    }
                
                if(dist[node] + 1 < dist[it]){
                    // Find the weight for the edge from node to it
                    
                    dist[it] = dist[node] + weight;
                }
                
                indegree[it]--;

                if (indegree[it] == 0) {
                    q.add(it);
                }
            }
        }

        for (int i = 0; i < dist.length; i++) {
            if (dist[i] == (int) 1e9) {
                dist[i]=-1;
            }
        }
    }



    //Using Dijkstra's Algorithm
    //Printing the list
    public static void dijkstra(int n , int m , int edges[][]){
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            adj.get(edges[i][0]).add(new Pair(edges[i][1], edges[i][2]));
            adj.get(edges[i][1]).add(new Pair(edges[i][0], edges[i][2]));
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((x, y) -> x.distance - y.distance);

        int dist[] = new int[n-1];
        int parent[] = new int[n-1];

        Arrays.fill(dist, (int)1e9);
        dist[1] = 0;
        pq.add(new Pair(0,1));
        while (!pq.isEmpty()) {
            int dis = pq.peek().distance;
            int node = pq.peek().node;
            pq.poll();

            for (Pair it : adj.get(node)) {
                int adjNode = it.node;
                int edgeWeight = it.distance;

                if (dis + edgeWeight < dist[adjNode]) {
                    dist[adjNode] = dis + edgeWeight;
                    pq.add(new Pair(dis+edgeWeight, adjNode));
                    parent[adjNode] = node;
                }
            }
        }

        ArrayList<Integer> path = new ArrayList<>();
        if (dist[n] == -1) {
            path.add(-1);
            return;
        }

        int node = n;
        while (parent[node] != node) {
            path.add(node);
            node = parent[node];
        }

        path.add(1);
        Collections.reverse(path);


    }

    public static void main(String[] args) {
        
    }
}