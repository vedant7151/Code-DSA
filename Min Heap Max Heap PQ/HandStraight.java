import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HandStraight {

    public static boolean isNStraightHand(int[] hand, int groupSize) {
         if (hand.length % groupSize != 0)
            return false;

        Map<Integer, Integer> count = new HashMap<>();
        for (int card : hand) {
            count.put(card, count.getOrDefault(card, 0) + 1);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(count.keySet());

        while (!minHeap.isEmpty()) {
            int first = minHeap.peek();  // smallest available card

            for (int i = first; i < first + groupSize; i++) {
                if (!count.containsKey(i))
                    return false;

                count.put(i, count.get(i) - 1);

                if (count.get(i) == 0) {
                    if (i != minHeap.peek())  // must be the smallest
                        return false;
                    minHeap.poll();  // remove from heap
                }
            }
        }

        return true;
    }
    public static void main(String[] args) {
        int nums[] = {1,2,3,6,2,3,4,7,8};
        System.out.println(isNStraightHand(nums, 3));
    }
}
