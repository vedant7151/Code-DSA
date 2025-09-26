public class MaxOdd {

    public static String largestOddNumber(String num) {
        int n = Integer.parseInt(num);

        if(n%2 != 0){
            return num;
        }
        else{
            int ans = 0;
        while (n != 0) {
            int a = n%10;
            if (a%2 != 0) {
                ans = Math.max(ans, a);
            }

            n = n /10;
        }

        if (ans == 0) {
            return "";
        }

        return Integer.toString(ans);
        }
    }

    public static void main(String[] args) {
        String s = "5270";
        System.out.println(largestOddNumber(s));
    }
}