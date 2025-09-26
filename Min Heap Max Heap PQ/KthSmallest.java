import java.util.PriorityQueue;

public class KthSmallest {


    //Used Min Heap
    public static int KLarge(int []nums , int k){
        int ans = 0;
        PriorityQueue <Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < k; i++) {
            pq.add(nums[i]);
        }

        for (int i = k; i < nums.length; i++) {
            if (nums[i] > pq.peek()) {
                pq.poll();
                pq.add(nums[i]);
            }
        }

        ans = pq.peek();
        return ans;

    }
    

    // Using Max Heap
    public static int Ksmall(int []arr , int k){
        int ans = 0;
        PriorityQueue <Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int i = 0; i < k; i++) {
            pq.add(arr[i]);
        }

        for (int i = k; i < arr.length; i++) {
            if (arr[i] < pq.peek()) {
                pq.poll();
                pq.add(arr[i]);
            }
        }

        ans = pq.peek();
        return ans;
    }

    public static void main(String[] args) {
        int nums[] = {7,10,4,3,20,15};
        int k = 3;
        System.out.println(Ksmall(nums, k));
        System.out.println(KLarge(nums, k));

    }

}
