public class PeakElement {
    public static int findPeakElement(int[] nums) {
    
        int low = 1;
        int n = nums.length;
        int high = nums.length -2;

        if (nums.length == 1) {
            return 0;
        }

        if (nums[0] > nums[1]) {
            return 0;
        }

        if (nums[n-1] > nums[n-2]) {
            return n-1;   
        }

        while (low<=high) {
            int mid = (low + high)/2;

            if (nums[mid] > nums[mid - 1] && nums[mid] > nums[mid+1] ) {
                return mid;
            }
            if (nums[mid] > nums[mid - 1]) {
                low = mid +1;
            }
            else  {
                high = mid -1;
            }

            
        }

        return -1;
    }
    public static void main(String[] args) {
        int nums[] = {3,4,3,2,1};
        System.out.println(findPeakElement(nums));
    }
}
