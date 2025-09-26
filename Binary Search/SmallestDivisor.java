public class SmallestDivisor {

    public static long calcSum(int[] nums, int threshold , long mid){
        long resSum = 0;

        for (int i = 0; i < nums.length; i++) {
            resSum += Math.ceilDiv(nums[i], mid);
        }
        return resSum;
    }

    public static int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        
        int maxi = 0;

        for (int i = 0; i < nums.length; i++) {
            maxi = Math.max(maxi, nums[i]);
        }

        int high = maxi;


        while (low<=high) {
            long mid = (low + high)/2;
            long ans = calcSum(nums, threshold, mid);;          

            if (ans > threshold) {
                low = (int) mid +1;
            }
            else{
                high = (int) mid -1;
            }

        }

        return low;
    }
    public static void main(String[] args) {
        int nums[] = {1,1,1,1};
        int threshold = 4;
        int res = smallestDivisor(nums, threshold);
        System.out.println(res);
        
    }
}
