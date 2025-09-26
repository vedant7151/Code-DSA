import java.util.PriorityQueue;

public class KthLargestSumSubArr {
    
    public static int maxSum(int arr[] , int k){
        PriorityQueue <Integer> pq = new PriorityQueue<>();
        
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];

                if (pq.size() <= k) {
                    pq.add(sum);
                }
                else{
                    if (sum > pq.peek()) {
                        pq.poll();
                        pq.add(sum);
                    }

                }
            }
        }
        return pq.peek();

    }

    public static void main(String[] args) {
     int arr[] = {1,2,3,4,6};
     System.out.println(maxSum(arr, 2));   
    }
}
