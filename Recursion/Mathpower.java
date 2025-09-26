public class Mathpower {

    public static double calcPow(double num , int n){

        if (n==0) {
            return 1;
        }

        if (n == 1) {
            return num;
        }
        return num* calcPow(num , n-1 );
    }
    public static void main(String[] args) {
        Double num  = 2.0000;
        int n = 3;
        Double res = calcPow(num, n);
        System.out.println(res);
    }
}
