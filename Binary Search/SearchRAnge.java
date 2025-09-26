public class SearchRAnge {

    public static int start(int nums[] , int x){
        int low = 0;
        int high = nums.length -1;
        int start = -1;
        while (low <=high) {

            int mid = (low + high) / 2;

            if (nums[mid] == x) {
                start = mid;
                high = mid -1;
            }

            else if (nums[mid] > x) {
               high = mid -1;
            }
            else{
                low = mid + 1;
            }

        }
        return start;
    }

        public static int end(int nums[] , int x){
        int low = 0;
        int high = nums.length -1;
        int end = -1;
        while (low <=high) {

            int mid = (low + high) / 2;
             if (nums[mid] == x) {
                end = mid;
                low = mid + 1;
            }

            else if (nums[mid] > x) {
               high = mid -1;
            }
            else{
                low = mid + 1;
            }
            


        }
        return end;
    }



    public static void main(String[] args) {
        int nums[] = {1, 1, 2, 2, 2, 2, 2, 3};
        int x = 2 ;
        int res1 = start(nums, x);
        int res2 = end(nums, x);

        System.out.println(res1);
        System.out.println(res2);

        int ans = res2 - res1 + 1;
        System.out.println(ans);

    }
}