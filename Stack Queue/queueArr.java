import java.util.LinkedList;
import java.util.Queue;

public class queueArr {
    

    //Using Linked List
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        // Enqueue (add elements)
        queue.add(10);
        queue.add(20);
        queue.add(30);

        // Traverse the queue
        System.out.println("Traversing queue:");
        for (Integer item : queue) {
            System.out.println(item);
        }

        // Dequeue (remove from front)
        System.out.println("Removed: " + queue.remove());  // 10

        // Peek (front without removing)
        System.out.println("Front: " + queue.peek());      // 20

        // Check if empty
        System.out.println("Is empty? " + queue.isEmpty());
    }
}
