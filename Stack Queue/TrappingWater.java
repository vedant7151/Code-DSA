public class TrappingWater {
    public static int trap(int[] height) {
        int ans = 0;
        int left = 0;
        int leftMax = 0;
        
        int right = height.length - 1;
        int rightMax = 0;

        while (left <= right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(height[right], rightMax);

            if (leftMax <= rightMax) {
                ans += leftMax - height[left];
                left++; 
            }
            else{
                ans += rightMax - height[right];
                right--;
            }

        }
        return ans;
    }

    public static void main(String[] args) {
        int height[] = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(height));
    }
}
