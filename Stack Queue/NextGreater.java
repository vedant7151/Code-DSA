import java.util.HashMap;
import java.util.Stack;

public class NextGreater {

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
       HashMap<Integer, Integer> nextGreater = new HashMap<>();
    Stack<Integer> st = new Stack<>();

    // Process nums2
    for (int num : nums2) {
        while (!st.isEmpty() && st.peek() < num) {
            nextGreater.put(st.pop(), num); // current num is the next greater
        }
        st.push(num);
    }

    // For remaining elements in stack, no greater element exists
    while (!st.isEmpty()) {
        nextGreater.put(st.pop(), -1);
    }

    // Build result for nums1 using the precomputed map
    int[] res = new int[nums1.length];
    for (int i = 0; i < nums1.length; i++) {
        res[i] = nextGreater.get(nums1[i]);
    }

    return res;
    }


    //Part2
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int res[] = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = 2*n-1; i >=0; i--) {
            while (!st.isEmpty() && st.peek()<=nums[i%n]) {
                st.pop();
            }

            if (i < n) {
                if (!st.isEmpty()) {
                    nums[i] = st.peek();
                }
                else{
                    nums[i] = -1;
                }
            }

            st.push(nums[i%n]);
        }
        return res;
    }

    public static void main(String[] args) {
        
    }
}