
import java.util.StringTokenizer;

public class Sort {
    public static void main(String[] args) {
        // int []nums = {7,4,9,12,1,2};
        // int n = nums.length;

        // //Insertion Sort

        // for (int i = 0; i < nums.length; i++) {
        //     int j = i;
        //     while (j>0 && nums[j-1] > nums[j]) {
        //         int temp = nums[j-1];
        //         nums[j-1] = nums[j];
        //         nums[j] = temp;
        //         j--;
        //     }
        // }

        //Bubble Sort
        // for (int i = 0; i < n-1; i++) {
        //     int didSwap = 0;
        //     for (int j = 0; j < n-1 - i; j++) {
        //         if (nums[j] > nums[j+1]) {
        //             int temp = nums[j];
        //             nums[j] = nums[j + 1];
        //             nums[j + 1] = temp;
        //             didSwap = 1;
        //         }
        //     }
        //     if (didSwap == 0) {
        //         System.out.println("Exit");
        //         break;
        //     }
        // }

        //Selection Sort
        // for(int i = 0 ; i<= n-1; i++){
        //     int mini = i;
        //     for(int j = i ; j<=n-1 ; j++){
        //         if(nums[j] < nums[mini]){
        //             mini = j;
        //         }
        //     }

        //     int temp = nums[i];
        //     nums[i] = nums[mini];
        //     nums[mini] = temp;
        // }

        // System.out.println("Sorted array");
        // for (int i = 0; i < nums.length; i++) {
        //     System.out.println(nums[i]);
        // }




        String s = "the sky is blue";
        StringTokenizer st = new StringTokenizer(s, " ");
        int c = st.countTokens();
        String s1 = "";
        for(int i = c ; i>0 ; i--){
            s1.concat(st.nextToken());
        }

        System.out.println(s1);
    }
}
