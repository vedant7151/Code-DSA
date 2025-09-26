public class MaxConsecutive1 {

    public static int longestOnes(int[] nums, int k) {
        int maxLen = 0;
        int l = 0;
        int r = 0;
        int zeroes = 0;

        while (r < nums.length) {
            if (nums[r] == 0) {
                zeroes++;
            }

            if (zeroes > k) {
                if (nums[l] == 0) {
                    zeroes -=1;
                }
                l++;
            }

            if (zeroes <=k) {
                int len = r-l +1;
                maxLen = Math.max(maxLen, len);
            }

            r++ ;
        }

        return maxLen;

    }

    public static void main(String[] args) {
        int nums[] = {1,1,1,0,0,0,1,1,1,1,0};
        int k = 2;
        System.out.println(longestOnes(nums, k));
    }
}
