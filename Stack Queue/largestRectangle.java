public class largestRectangle {

    public static int largestRectangleArea(int[] heights) {
        int ans= 0;
        int i =0;

        for (int j = 1; j < heights.length; j++) {
            int bar = Math.min(heights[i], heights[j]);

        
            ans = Math.max(ans, bar*2);
            i++;
        }
        return ans;
    }

    public static void main(String[] args) {
        int heights[] = {2,1,5,6,2,3};
        System.out.println(largestRectangleArea(heights));
    }
}
