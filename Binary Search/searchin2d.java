
//Part 1 
// public class searchin2d {
    // public static boolean lower(int nums[] , int x){
    //     int high = nums.length -1 ;
    //     int low = 0;
    //     int ans = nums.length;
    //     while (low<=high) {
    //         int mid = (low + high) / 2;
    //         if (nums[mid] == x) {
    //             return true;
    //         }
    //         else if (nums[mid] > x) {
    //             high = mid -1;
    //         }
    //         else{
    //             low = mid +1;
    //         }
    //     }
    //     return false;
    // }

//     public static boolean searchMatrix(int[][] matrix, int target) {

        // int m = matrix[0].length -1;
        // int low = 0;
        // int high = matrix.length -1;

        // while (low<=high) {
        //     int mid = (low + high) /2;

        //     if (matrix[mid][0] <= target && matrix[mid][m] >= target) {
        //         return lower(matrix[mid], target);    
        //     }
        //     else if (matrix[mid][0] < target) {
        //         low = mid +1;
        //     }
        //     else{
        //         high = mid -1;
        //     }
        // }

        // return false;    
//     }

//     public static void main(String[] args) {
        // int[][] matrix = {{1,3,5,7} , {10,11,16,20} , {23,30,34,60} };
        // int k = 33;
//         System.out.println(searchMatrix(matrix, k));
//     }
// }


// Part 2

public class searchin2d {


    public static boolean searchMatrix(int[][] matrix, int target) {

        int row = 0;
        int high = matrix[0].length -1 ;

        while (row < matrix.length && high >= 0) {
            System.out.println(row + " col " + high);
            if (matrix[row][high] == target) {
                return true;
            }
            else if (matrix[row][high] > target) {
                high--;
            }
            else{
                row++;
            }
        }


        return false;        
    }
    public static void main(String[] args) {
        int[][] matrix = {{-1,3}  };
        int k = 3;
        System.out.println(searchMatrix(matrix, k));
        
    }
}