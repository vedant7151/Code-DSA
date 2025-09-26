public class FindSingle {

    public static int singleNonDuplicate(int[] nums) {
        int ans = 0;
        int n = nums.length;

        if (nums[0] != nums[1]) {
            ans = nums[0];
        }
        if (nums[n-1] != nums[n-2]) {
            ans = nums[n-1];
        }

        int low =1 ;
        int high = n-2;
        while (low<=high) {
            int mid = (low + high)/2;
            if (nums[mid] != nums[mid-1]  && nums[mid] != nums[mid+1]  ) {
                ans = nums[mid];
            }
            if ((mid %2 == 0 && nums[mid]== nums[mid+1]) || (mid %2 == 1 && nums[mid]== nums[mid-1])  ) {
                low = mid +1;
            }
            else{
                high = mid -1;
            }
        }


        return ans;
    }
    public static void main(String[] args) {
        int nums[] = {1,1,2,2,3,3,4,5,5,6,6};
        System.out.println(singleNonDuplicate(nums));

    }
}
