import java.util.PriorityQueue;

public class MinRopeCost {

    public static int minCost(int[] arr) {
        int minCost = 0;
        if (arr.length == 0 || arr.length == 1) {
            return minCost;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < arr.length; i++) {
            pq.add(arr[i]);
        }


        while (pq.size() > 1) {
            minCost += pq.poll();
            minCost += pq.poll();
            pq.add(minCost);
        }

        
        // while (pq.size() > 1) {
        //     int a = pq.poll();
        //     int b = pq.poll();
        //     minCost += a + b;
        //     pq.add(a + b);
        // }
        return minCost;

    }

    public static void main(String[] args) {
        int arr[] = { 4, 2, 7, 6, 9 };
        System.out.println(minCost(arr));

    }
}