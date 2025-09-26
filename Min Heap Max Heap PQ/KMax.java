import java.util.Collections;
import java.util.PriorityQueue;

public class KMax {

    public static int findKthSmallest(int[] nums , int k){
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int num : nums) {
            maxHeap.add(num);
            if (maxHeap.size() > k) {
                maxHeap.poll();  // remove largest
            }
        }

        // Top of heap is k-th smallest
        return maxHeap.peek();
    }
    
    public static int findKthLargest(int[] nums, int k) {
        int ans = 0;

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < nums.length; i++) {
            maxHeap.add(nums[i]);
        }

        int f = k-1;

        while (f>0) {
            maxHeap.remove();
            f--;
        }

        ans = maxHeap.peek();


        return ans;
    }

    public static void main(String[] args) {

        
        int nums[] = {3,2,1,5,6,4};
        int k = 2;
        System.out.println(findKthSmallest(nums, k));

    }
}
