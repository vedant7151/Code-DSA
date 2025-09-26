public class BinarySubArray {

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
            sum += nums[r];

            while (sum > goal) {
                sum -= nums[l];
                l = l+1;
            }
            
            count = count + (r-l+1);

            r++;
        }

        return count;
    }

    public static int numSubarraysWithSum(int[] nums, int goal) {
        return CountSubArrays(nums, goal) - CountSubArrays(nums, goal-1);
    }

    public static void main(String[] args) {
        int nums[] = { 1, 0, 1, 0, 1 };
        int goal = 2;
        System.out.println(numSubarraysWithSum(nums, goal));
    }
}
