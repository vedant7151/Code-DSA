public class FloorCeil {

    public static void floor(int nums[] , int x){
        int low = 0;
        int high = nums.length -1;
        int floor = -1;

        while (low <=high) {
            int mid = (low + high)/2;
            if (nums[mid] <=x) {
                floor = nums[mid];
                low = mid + 1;
            }
            else{
                high = mid -1 ;
            }
        }
        System.out.println("Floor is " + floor);
    }

    public static void ceil(int nums[] , int x){
        int low = 0;
        int high = nums.length -1;
        int ceil = -1;

        while (low <=high) {
            int mid = (low + high)/2;
            if (nums[mid] >=x) {
                ceil = nums[mid];
                high = mid -1 ;
                
            }
            else{
                low = mid + 1;
            }
        }
        System.out.println("Ceil is " + ceil);
    }
    public static void main(String[] args) {
        int arr[] ={3, 4, 4, 7, 8, 10};
        int x = 5;
        floor(arr, x);
        ceil(arr, x);
    }
}
