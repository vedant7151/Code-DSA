public class KthMissing {

    public static int findKthPositive(int[] arr, int k) {
        int low = 0 ;
        int n = arr.length;
        int high = n-1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int missing = arr[mid] - (mid + 1);
            if (missing < k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return k + high + 1;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4};
        int k = 2;

        int res = findKthPositive(arr, k);
        System.out.println(res);
    }
}
