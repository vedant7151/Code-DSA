public class GoodSubArr {

    public static int CountSubArrays(int[] nums, int goal) {
        int count = 0;
        int n = nums.length;
        int l = 0;
        int r = 0;
        int sum = 0;

        if (goal < 0) {
            return 0;
        }

        while (r < n) {
            sum += nums[r]%2;

            while (sum > goal) {
                sum -= nums[l]%2;
                l = l+1;
            }
            
            count = count + (r-l+1);

            r++;
        }

        return count;
    }

    public static int numberOfSubarrays(int[] nums, int k) {
        
        
        return CountSubArrays(nums, k) - CountSubArrays(nums, k-1);
    }
    public static void main(String[] args) {
        int nums[] = {1,1,2,1,1};
        int k = 3;
        System.out.println(numberOfSubarrays(nums, k));
    }
}