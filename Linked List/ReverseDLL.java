public class ReverseDLL {

    static class Node {
    int data;
    Node next;
    Node back;

    Node(int data1 , Node next1 , Node back1){
        this.data = data1;
        this.next = next1;
        this.back = back1;
    }

    Node(int data1){
        this.data = data1;
        this.next = null;
        this.back = null;
    }

    }

    public static Node convert2DLL(int arr[]){
    Node head = new Node(arr[0]);
    Node prev = head;

    for (int i = 1; i < arr.length; i++) {
        Node temp = new Node(arr[i] , null , prev);
        prev.next = temp;
        prev = temp;
    }

    return head;
    }

    public static Node reverseLL(Node head){

        if (head == null || head.next == null) {
            return head;
        }

        Node current = head;
        Node temp = null;

        while (current !=null) {
            temp = current.back;
            current.back = current.next;
            current.next = temp;

            current = current.back;
        }

        return temp.back;
    }

    public static void main(String[] args) {
        int arr[] = {4,3,2,1};
        Node head = convert2DLL(arr);
        head = reverseLL(head);
        
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }


    }
}
