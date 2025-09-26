import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Sum4 {

    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        int start = 0;
        int end = nums.length - 1;

        

        while (end - start != 4) {
            int a = start + 1;
            int b = end - 1;

            while (a < b) {
                int sum = nums[start] + nums[end] + nums[a] + nums[b];

                if (sum == target) {
                    res.add(Arrays.asList(nums[start], nums[end], nums[a], nums[b]));
                    a++;
                    b--;

                    while (a<b && nums[a] == nums[a-1]) {
                        a++;
                    }

                    while (a<b && nums[b] == nums[b+1]) {
                        b--;
                    }
                }
                else if (sum < target) {
                    a++;
                }
                else{
                    b--;
                }

            }

            start++;
            while (nums[start] == nums[start-1] && end-start!=4) {
        
                    start++;
                
            }
            end--;

            while (nums[end] == nums[end+1] && end-start!=4) {
                    end--;
            }



        }

        return res;
    }

    public static void main(String[] args) {

    }
}
