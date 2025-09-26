public class SquareRoot {

    public static void square(int n){
        int low = 1 ; 
        int high = n ;
        while (low<=high) {
            long mid  = (low + high)/2;
            
            long val = mid * mid;

            if (val<=n) {
                low = (int)(mid + 1);
            }
            else{
                high = (int)(mid -1);
            }
        }

        System.out.println(high);
    }
   
    public static int NthRoot(int m , int n){
        
        int low = m;
        int cnt = 0;
        int ans = -1;

        int high = n ;

        while (low<=high) {
            long val = low*low;

            if (val == n) {
                ans = cnt;
            }

            else if (val < n) {
                cnt++;
                val = val * low;
            }
            else{
                break;
            }
        }
        
        return ans;
    }
    public static void main(String[] args) {
        int num= 48;

        // square(num);

        int m = 3 ;
        int n = 27;
        int res = NthRoot(m, n);
        System.out.println(res);





    }
}
