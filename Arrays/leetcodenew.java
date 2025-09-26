public class leetcodenew {
    public static void main(String[] args) {
        int []nums = {3,12,5,8};

        int first = 0;
        int second = 0;
        int third = 0;

        for (int i = 0; i < nums.length; i++) {
            if (first == nums[i] || second== nums[i]  || third== nums[i]) {
                continue;
            }  
            if(first == 0 || nums[i]>first){
                third = second;
                second= first;
                first = nums[i];
            }            
            if (second==0 || nums[i]>second) {
                third = second;
                second = nums[i];
            }

            if (third == 0 || nums[i]> third) {
                third = nums[i];
            }
        }

        System.out.println("First element" + first);
        System.out.println("Second element" + second);
        System.out.println("Third elemrnt" + third);
        // for (int i = 0; i < 7; i++) {

           

        //         if (nums[i] == 0 && nums[i+1]!=0) {
        //             int temp = nums[i+1];
        //             nums[i+1] = nums[i];
        //             nums[i] = temp;
        //         } 
        //         else if(nums[i] == 0 && nums[i+1]==0){
        //             int j = nums[i];
        //             nums[i] = nums[i+2];
        //             nums[i+2] = j;         
        //         }
        //         else{
        //             continue;
        //         }

        // }


        // for (int v = 0; v < nums.length; v++) {
        //     System.out.println(nums[v]);
        // }
    }
}
//[1,3,12,0,0]