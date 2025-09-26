
public class KOKOBANANA {
    public static int minEatingSpeed(int[] piles, int h) {
        int maxNum = 0;
        for (int i = 0; i < piles.length; i++) {
            maxNum = Math.max(maxNum, piles[i]);
        }

        int low = 1;
        int high = maxNum;
        while (low <= high) {
            long mid = (low + high)/2;

            long totHour = totalHours(piles, mid);
            if (totHour <= h) {
                 high =(int)  mid -1 ;
                
            }
            else{
               low = (int) mid + 1;
            }
            
        }
        return low;
    }

    public static long totalHours(int piles[] , long i){
        long hours = 0;

        for (int j = 0; j < piles.length; j++) {
            hours+= (long)(Math.ceilDiv(piles[j], i));
        }

        return hours;
    }
    public static void main(String[] args) {
        int piles[] = {3,6,7,11};
        int h = 8;
        
        int res = minEatingSpeed(piles, h);
        System.out.println(res);
    }
}
