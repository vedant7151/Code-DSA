import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class NGE {

    public static int[] nextLesser(int []nums){
        int n = nums.length;
int nle[] = new int[n];
Stack<Integer> ste = new Stack<>();

for (int i = n - 1; i >= 0; i--) {
    while (!ste.isEmpty() && ste.peek() >= nums[i]) {
        ste.pop();
    }

    if (!ste.isEmpty()) {
        nle[i] = ste.peek();
    } else {
        nle[i] = -1;
    }

    ste.push(nums[i]);
}

        return nle;
    }
    

    public static int[] nextGreaterElementpart1(int []nums1 , int[] nums2){
        Map<Integer , Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < nums2.length; i++) {
            while (!stack.empty() && stack.peek() < nums2[i]) {
                map.put(stack.pop(), nums2[i]);
            }
            stack.push(nums2[i]);
        }

        for (int i = 0; i < nums1.length; i++) {
            nums1[i] = map.containsKey(nums1[i]) ? map.get(nums1[i]) : -1;
        }
        return nums1;
    }


    public static int[] nextGreaterElementpart2(int []nums ){
         int n = nums.length;
        int nge[] = new int[n];
        Stack < Integer > st = new Stack < > ();
        for (int i = 2 * n - 1; i >= 0; i--) {
            while (st.isEmpty() == false && st.peek() <= nums[i % n]) {
                st.pop();
            }

            if (i < n) {
                if (st.isEmpty() == false) nge[i] = st.peek();
                else nge[i] = -1;
            }

            st.push(nums[i % n]);
        }
        return nge;
    }
    public static void main(String[] args) {
        int nums1[] = {4,1,2};
        int nums2[] = {1,2,1};

        int[] nums = {4, 8, 5, 2, 25};
        int ans[] = nextGreaterElementpart2(nums);

        for (int i = 0; i < ans.length; i++) {
            System.out.println(ans[i]);
        }
    }
}