import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class leetcode {
    public static void main(String[] args) {
        int []nums = {-1,0,1,2,-1,-4};    
        int n = nums.length;
        List<List<Integer>> x = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            List<Integer> row = new ArrayList<>();
            int val = 1;

            for (int j = 0; j <= i; j++) {
                row.add(val);
                val = val * (i - j) / (j + 1);
            }

            x.add(row);
        }

    }
}
//  [5,6,7,1,2,3,4]
