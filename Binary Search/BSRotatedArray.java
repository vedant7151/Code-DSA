public class BSRotatedArray {

    public static boolean searchRotated2(int[] nums, int target){
        boolean ans = false;

        int low = 0;
        int high = nums.length -1;
        while (low<=high) {
            int mid = (low + high)/2;
            if (nums[mid] == target) {
                ans = true;
            }

            if (nums[low] == nums[mid] && nums[mid] == nums[high] ) {
                low = low + 1;
                high = high -1;
                continue;
            }
            if (nums[low] <= nums[mid]) {
                if (nums[low] <= target && target <= nums[mid]) {
                    high = mid -1;
                }
                else{
                    low = mid +1;
                }
            }
            else{
                if (nums[mid] <= target && target <= nums[high]) {
                    low = mid +1;
                }
                else{
                    high = mid -1;
                }
            }
        }

        return ans;

    }

    //no duplicates
    public static int searchRotated1(int[] nums, int target) {
        int ans = -1;
        int low = 0;
        int high = nums.length -1;
        

        while (low<= high) {
            int mid = (low + high)/2;
            if (nums[mid] == target) {
                ans = mid;
            }

            if (nums[low] <= nums[mid]) {
                if (nums[low] <= target && target <= nums[mid]) {
                    high = mid -1;
                }
                else{
                    low = mid +1;
                }
            }
            else{
                if (nums[mid] <= target && target <= nums[high]) {
                    low = mid +1;
                }
                else{
                    high = mid -1;
                }
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        int nums1[] = {1,3};
        int target1 = 3;
        // int res = searchRotated1(nums1, target1);
        // System.out.println(res);


        int nums2[] = {1,0,1,1,1};
        int target2 = 0;
        boolean res2 = searchRotated2(nums2, target2);
        System.out.println(res2);


    }
}
