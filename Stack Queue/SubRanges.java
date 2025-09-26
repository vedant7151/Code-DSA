import java.util.Stack;

public class SubRanges {

    public long sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int MOD = (int)1e9 + 7;

        int[] left = new int[n];   // distance to previous smaller
        int[] right = new int[n];  // distance to next smaller

        // Find left[]
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }
            left[i] = st.isEmpty() ? (i + 1) : (i - st.peek());
            st.push(i);
        }

        // Find right[]
        st.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            right[i] = st.isEmpty() ? (n - i) : (st.peek() - i);
            st.push(i);
        }

        // Calculate result
        long ans = 0;
        for (int i = 0; i < n; i++) {
            ans = (ans + (long) arr[i] * left[i] * right[i]) % MOD;
        }

        return  ans;
    }



    public long sumSubarrayMaxs(int[] arr) {
    int n = arr.length;
    int MOD = (int)1e9 + 7;

    int[] left = new int[n];   // distance to previous greater
    int[] right = new int[n];  // distance to next greater

    // Find left[]
    Stack<Integer> st = new Stack<>();
    for (int i = 0; i < n; i++) {
        while (!st.isEmpty() && arr[st.peek()] < arr[i]) {
            st.pop();
        }
        left[i] = st.isEmpty() ? (i + 1) : (i - st.peek());
        st.push(i);
    }

    // Find right[]
    st.clear();
    for (int i = n - 1; i >= 0; i--) {
        while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
            st.pop();
        }
        right[i] = st.isEmpty() ? (n - i) : (st.peek() - i);
        st.push(i);
    }

    // Calculate result
    long ans = 0;
    for (int i = 0; i < n; i++) {
        ans = (ans + (long) arr[i] * left[i] * right[i]) % MOD;
    }

    return  ans;
}


    public long subArrayRanges(int[] nums) {
        return sumSubarrayMaxs(nums) - sumSubarrayMins(nums);
    }
}
