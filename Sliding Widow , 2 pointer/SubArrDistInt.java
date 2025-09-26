import java.util.HashMap;

public class SubArrDistInt {

    public static int CountArray(int[] nums, int k){

        if (k < 0) {
            return 0;
        }

        HashMap <Integer , Integer> mpp = new HashMap<>();
        int r = 0;
        int l = 0;
        int count = 0;

        int n = nums.length;

        while (r < n) {
            mpp.put(nums[r], mpp.getOrDefault(nums[r], 0) + 1);

            while (mpp.size() > k) {
                mpp.put(nums[l], mpp.get(nums[l]) - 1);
                if (mpp.get(nums[l]) == 0) {
                    mpp.remove(nums[l]);
                }
                l++;
            }

            // You can process the window here (e.g., count max length, etc.)
            count = count +  (r - l + 1);
            r++;
        }



        return count;
    }


    public static int subarraysWithKDistinct(int[] nums, int k) {
        return CountArray(nums, k) - CountArray(nums, k-1);
    }

    public static void main(String[] args) {
        int nums[] = {1,2,1,2,3};
        System.out.println(subarraysWithKDistinct(nums, 2));
    }
}
