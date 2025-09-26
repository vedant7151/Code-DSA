public class minBits {
    public static String convert2Binary(int n){
        StringBuilder sb = new StringBuilder();
        while (n != 1) {
            if (n%2 == 0) {
                sb.append("1");
            }
            else{
                sb.append("0");
            }

            n = n/2;
        }
        return sb.toString();
    }

    public int minBitFlips(int start, int goal) {
        // int cnt = 0;
        // int res = start^goal;
        // String numBinary = convert2Binary(res);

        // for (int i = 0; i < numBinary.length(); i++) {
        //     if (numBinary.charAt(i)=='1') {
        //         cnt++;
        //     }
        // }
        // return cnt;

        //OR 
        int res = start ^ goal;
        return Integer.bitCount(res);
    }
}
