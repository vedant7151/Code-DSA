import java.util.ArrayList;
import java.util.List;

public class GenerateSubSet {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;

        int subset = 1<<n;

        for (int i = 0; i < subset-1; i++) {
            List<Integer> ans = new ArrayList<>();
             for (int j = 0; j < nums.length; j++) {
                if ((i & (1<<j)) != 0) {
                    ans.add(nums[j]);
                }
             }
            res.add(ans);
        }

        return res;
    }

    public static int findXOR(int L, int R){
        int res = 0;
        int i = L;
        while (L!=R+1) {
            res = res^L;
            L++;
        }
        return res;
    }
    public static void main(String[] args) {
        System.out.println(findXOR(1, 3));
    }
}
