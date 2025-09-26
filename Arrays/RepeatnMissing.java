
import java.util.Arrays;

public class RepeatnMissing {

    public static void main(String[] args) {
        int nums[] = {3,1,2,5,4,6,7,5};
        int n = nums.length;
        int res[] = new int[2];
        
        Arrays.sort(nums);
        for (int i = 0; i < nums.length -1; i++) {
            if (nums[i]  == nums[i+1]) {
                res[0] = nums[i];
            }
        }

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum +=nums[i];
        }

        int a = (n*(n+1))/2;
        res[1] = -1* (sum - a - res[0]);




        System.out.println("Solution");
        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i]);
        }
    }


}