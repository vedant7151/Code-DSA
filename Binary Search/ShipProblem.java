public class ShipProblem {

    public static int posWei(int weights[] , int days , int mid){
        int weight = 0;
        int strres = 1; // Start with 1 day

        for (int i = 0; i < weights.length; i++) {
            if (weight + weights[i] > mid) {
                strres++;
                weight = weights[i];
            } else {
                weight += weights[i];
            }

            // Early exit if days exceeded
            if (strres > days) return strres;
        }

        return strres;
    }

    public static int shipWithinDays(int[] weights, int days) {
        int sum = 0;
        int maxi = 0 ;
        for (int i = 0; i < weights.length; i++) {
            sum+= weights[i];
            maxi = Math.max(maxi, weights[i]);
        }

        int low = maxi;
        int high = sum;

        while (low <= high) {
            int mid = (low + high) /2;
            int mindays = posWei(weights, days, mid);

            if (mindays <= days ) {
                high = mid -1;
            }
            else{
                low = mid +1;
            }

        }

        return low;
    }   

    public static void main(String[] args) {
        int weights[] = {1,2,3,4,5,6,7,8,9,10};
        int days = 5;
        int ans = shipWithinDays(weights, days);
        System.out.println(ans);
    }
}
