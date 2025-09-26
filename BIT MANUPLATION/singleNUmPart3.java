public class singleNUmPart3 {


    public static void singleNumber(int nums[]){
        int res = 0;
        int b1 = 0;
        int b2 = 0;
        for (int i = 0; i < nums.length; i++) {
            res = res^nums[i];
        }

        int rightMost = (res & res-1) & res; 
        for (int i = 0; i < nums.length; i++) {
            if ((nums[i] & rightMost) != 0) {
                b1 = b1^nums[i];
            }
            else{
                b2 = b2^nums[i];
            }
        }

        int resArr[]= {b1,b2};
    }

    public static void main(String[] args) {
        
    }
}
