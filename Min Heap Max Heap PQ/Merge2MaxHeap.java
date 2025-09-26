import java.util.PriorityQueue;

public class Merge2MaxHeap {

    public static int[] mergeHeaps(int[] a, int[] b, int n, int m) {
        
       if (a == null && b == null) {
        return null;
    }

    // Max heap
    PriorityQueue<Integer> pq = new PriorityQueue<>((c, d) -> d - c);

    // Add all elements of array a
    for (int i = 0; i < n; i++) {
        pq.add(a[i]);
    }

    // Add all elements of array b
    for (int i = 0; i < m; i++) {
        pq.add(b[i]);
    }

    // Convert to int[]
    int[] result = new int[pq.size()];
    int i = 0;
    while (!pq.isEmpty()) {
        result[i++] = pq.poll(); // Poll gives max element first
    }

    return result;
        
    }

    public static void main(String[] args) {
        int a[] = {10, 5, 6, 2};
        int b[] = {12,7,9};
        System.out.println(mergeHeaps(a, b, a.length, b.length));
    }
}