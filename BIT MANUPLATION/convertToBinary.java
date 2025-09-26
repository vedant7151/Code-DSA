public class convertToBinary {

    public static String convert2Binary(int n){
        StringBuilder sb = new StringBuilder();
        while (n != 1) {
            if (n%2 == 0) {
                sb.append("1");
            }
            else{
                sb.append("0");
            }
        }
        return sb.reverse().toString();
    }

    public static int convert2Decimal(String n){
        
        int res = 0;
        int len = n.length();
        int p2 = 1;
        for (int i = len -1; i > 0; i--) {
            if (n.charAt(i) == '1') {
                res += p2;
            }
            p2 = p2*2;
        }
        return res;
    }

    public static void swap(int a , int b){
        a = a^b;
        b = a^b;
        a = a^b;
    }

    public static boolean checkIthBit(int n , int i){ 
        // return (n & (1<<i))!=0;

        return ((n>>i) & 1) == 1;
    }

    public static int setIthBit(int n , int i){
        return (n | (1<<i) );
    }

    public static int clearIthBit(int n , int i){
        return n & ~(i << i) ;
    }

    public static void main(String[] args) {   
    }
}