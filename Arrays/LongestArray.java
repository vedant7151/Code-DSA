import java.util.HashMap;
import java.util.Map;

public class LongestArray {
    //Longest Subarray with given Sum K(Positives)
    public static void LongArrayPos(int []nums , int n , long k){
        HashMap<Long , Integer> preSumMap  = new HashMap<>();
        long sum = 0;
        int maxLen = 0;
        for (int i = 0; i < nums.length; i++) {
            sum+= nums[i];

            if (sum == k) {
                maxLen = Math.max(maxLen, i+1);
            }

            long rem = sum - k;

            if (preSumMap.containsKey(rem)) {
                int len = i - preSumMap.get(rem);
                maxLen = Math.max(maxLen, len);
            }

            //Finally, update the map checking the conditions:
            if (!preSumMap.containsKey(sum)) {
                preSumMap.put(sum, i);
            }

           
        }
        System.out.println(maxLen);
    }

    public static void LongArrayNeg(int []nums , int n , long k){
        
    }
    public static void main(String[] args) {
        int []nums1 = {-10, 5, 2, 7, 1, -10};
        int n = nums1.length;
        long k = 15;
        LongArrayPos(nums1, n, k);

    }
}
