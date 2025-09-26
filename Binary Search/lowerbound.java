public class lowerbound {
    public static void upper(int nums[] , int x){
        int high = nums.length -1 ;
        int low = 0;
        int ans = nums.length;
        while (low<=high) {
            int mid = (low + high) / 2;

            if (nums[mid] > x) {
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid +1;
            }
        }

        System.out.println(ans);

    }
    public static void lower(int nums[] , int x){
        int high = nums.length -1 ;
        int low = 0;
        int ans = nums.length;
        while (low<=high) {
            int mid = (low + high) / 2;

            if (nums[mid] >= x) {
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid +1;
            }
        }

        System.out.println(ans);
    }
    public static void main(String[] args) {
        int nums[] = {3, 5, 8, 15, 19};
        int x = 9;
        lower(nums, x);

        int nums1[] = {3, 5, 8, 9, 15, 19};
        int x1 =9;
        upper(nums1, x1);
        
    }
}