public class Rowwithmax1 {
        public static int upper(int nums[] , int x){
        int high = nums.length -1 ;
        int low = 0;
        int ans = nums.length;
        while (low<=high) {
            int mid = (low + high) / 2;

            if (nums[mid] > x) {
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid +1;
            }
        }
        return ans;
    }

    public static int lower(int nums[] , int x){
        int high = nums.length -1 ;
        int low = 0;
        int ans = nums.length;
        while (low<=high) {
            int mid = (low + high) / 2;
            if (nums[mid] >= x) {
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid +1;
            }
        }
        return ans;
    }
    

    public static void cntOnes(int mat[][]){

        int idx = -1;
        int cnt_ones = 0;

        for (int i = 0; i < mat.length; i++) {
            int low = lower(mat[i], 1);
            int up = upper(mat[i], 1);
            int cnt_max = up - low;

            if (cnt_max > cnt_ones) {
                idx = i;
                cnt_ones = cnt_max;
            }
            

        
        }

        System.out.println("idx" + idx);
    }

    public static void main(String[] args) {
        int mat[][] = {{0,0,1} , {0,1,1}, {0,0,0}};
        cntOnes(mat);
    }
}
