public class splitArray {

    public static int func(int nums[] , int i){

        int sum = 0;
        int cnt = 1;

        for (int j = 0; j < nums.length; j++) {
            
            if (sum + nums[j] <= i) {
                sum += nums[j];
            }
            else{
                cnt ++ ;
                sum = nums[j];
            }
            
        }

        return cnt;
    }
    public static int splitArrayintoHalf(int[] arr, int k) {

        int low = arr[0];

        int high = 0;
        for (int i = 0; i < arr.length; i++) {
            low = Math.max(low, arr[i]);
            high += arr[i];
        }

        while (low<= high) {
            int mid = (low + high) /2;
            int ans = func(arr, mid);

            if (ans > k) {
                low = mid +1;
            }
            else{
                high  = mid -1;
            }
        }
        return low;
    }
    public static void main(String[] args) {
        int nums[] = {10,20,30,40};
        int k = 2;
        int res = splitArrayintoHalf(nums, k);
        System.out.println(res);
    }
}
