public class BloomFLower {

    public static int possible(int bloomDay[] , int day , int m , int k ){

        int nofB = 0;
        int cnt = 0;
        for (int i = 0; i < bloomDay.length; i++) {
            if (bloomDay[i] <= day) {
                cnt++;
            }
            else{
                nofB += Math.floorDiv(cnt, k);
                cnt = 0;
            }
        }
        nofB += Math.floorDiv(cnt, k);



        return nofB;
    }
    public static int minDays(int[] bloomDay, int m, int k) {

        if (m*k > bloomDay.length) {
            return -1;
        }

        int min = bloomDay[0];
        int max = bloomDay[0];
        for (int i = 0; i < bloomDay.length; i++) {
            max =  Math.max(max, bloomDay[i]);
            min = Math.min(min, bloomDay[i]);
        }

        int low = min;
        int high = max;

        while (low <=high) {
            int mid = (low +high)/2;
            int ans = possible(bloomDay, mid, m, k);

            if (ans <m) {
                low = mid +1;
            }
            else{
                high = mid -1;
            }
        }



        return low;
    }
    
    public static void main(String[] args) {
        int bloomDay[] = {7,7,7,7,13,11,12,7,7};
        int m = 2;
        //m - no. of bocase
        //k - no. of adjacent
        int k = 3;
        int res = minDays(bloomDay, m, k);
        System.out.println(res);

    }
}
