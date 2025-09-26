import java.util.LinkedList;
import java.util.Stack;

public class stackArr {

    //Using Array
    public static void StackusingArray(){
        Stack <Integer> st = new Stack<>();

        st.push(1);
        st.push(2);
        st.push(3);
        st.push(5);

        st.pop();
        st.pop();


        for (int i = 0; i < st.size(); i++) {
            System.out.println(st.get(i));
        }
        System.out.println(st.peek());
        System.out.println(st.isEmpty());
    }

    //using Linked List
    public static void StackLinkedList(){

        LinkedList<Integer> stack = new LinkedList<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        // Traverse stack from top to bottom
        System.out.println("Traversing stack:");
        for (Integer element : stack) {
            System.out.println(element);
        }

        // Stack operations
        System.out.println("Popped: " + stack.pop());     // Removes top (30)
        System.out.println("Peek: " + stack.peek());      // Top (20)
        System.out.println("Is Empty: " + stack.isEmpty());
    }
    
    
    //Implementation of stack using queue
    public static void StackUsingQueue(){

    }
    public static void main(String[] args) {
        StackusingArray();
        StackLinkedList();
    }



    
}
