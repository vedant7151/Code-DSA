public class JumpGame2 {

    public static int jump(int[] nums) {
        int maxJump = 0;
        int maxIndex =0 ;
        for(int i=0 ; i<nums.length ; i++){
            int sum = i + nums[i];
            if (sum > maxIndex) {
                maxIndex = sum;
                maxJump++;
            }

            if (maxIndex >= nums.length-1) {
                break;
            }
            
        }
        return maxJump;
    }
    public static void main(String[] args) {
        int nums[] = {2, 3, 0, 1, 4};
        System.out.println(jump(nums));
    }
}
