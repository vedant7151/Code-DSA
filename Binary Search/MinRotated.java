public class MinRotated {

    public static int findMin(int nums[]){
        int ans = Integer.MAX_VALUE;
        int low = 0;
        int high = nums.length -1;
        while (low<=high) {
            int mid = (low + high)/2;
            ans = Math.min(ans, nums[mid]);
            if (nums[low] <= nums[mid]) {
                
                if (nums[mid] <= nums[high]) {
                    high = mid -1;
                }
                else{
                    low = mid +1;
                }
            }
            else{
                if (nums[mid] > nums[high]) {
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
        int nums[] = {5,1,2,3,4};
        System.out.println(findMin(nums));
    }
}
