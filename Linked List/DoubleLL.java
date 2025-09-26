public class DoubleLL {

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

    public static Node DeleteNodeHead(Node head){
        if (head == null || head.next == null) {
            return null;
        }
        Node temp = head;
        head = head.next;
        head.back = null;
        temp.next = null;
        return head;
    }


    public static Node DeleteNodeTail(Node head){
        if (head == null || head.next == null) {
            return null;
        }
        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }
        Node prev = temp.back;
        temp.back = null;
        prev.next = null;
        return head;
    }

    public static Node DeleteKthNode(Node head , int k){
        if (head == null ) {
            return null;
        }

        int cnt = 0;
        Node temp = head;

        while (temp!= null) {
            cnt++;
            if (cnt == k) {
                break;
            }
            temp = temp.next;
        }
        Node previous = temp.back;
        Node front = temp.next;

        if (previous == null && front == null) {
            return null;
        }
        else if (previous == null) {
            return DeleteNodeHead(head);
        }
        else if (front == null) {
            return DeleteNodeTail(head);
        }
        else{
            previous.next = front;
            front.back = previous;
            temp.next = null;
            temp.back = null;
            return head;
        }
       
    }

    //Never pass head of the list
    public static void DeleteNode(Node temp){
        Node prev = temp.back;
        Node front = temp.next;

        if (front == null) {
            prev.next= null;
            temp.back = null;
        }
        
        prev.next = front;
        front.back = prev;
        temp.next = null;
        temp.back = null;


    }

    public static Node InsertB4Head(Node head , int val){
        Node temp = new Node(val , head , null);
        head.back = temp;
        return temp;
    }

    public static Node InsertB4Tail(Node head , int val){

        if (head.next == null) {
            return InsertB4Head(head, val);
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        Node prev = temp.back;
        Node x = new Node(val , temp , prev);
        prev.next = x;
        temp.back = x;
        return head;
    }
    
    public static Node InsertB4Kth(Node head , int val , int k){

        if (k == 1) {
            return InsertB4Head(head, val);
        }

        int cnt = 0;
        Node temp = head;
        while (temp != null) {
            cnt++;
            if (cnt == k ) {
                break;
            }

            temp = temp.next;
        }
        Node prev = temp.back;

        Node newNode = new Node(val , temp , prev);
        prev.next = newNode;
        temp.back = newNode;
        return head;
    }


    //Never pass head
   public static void InsertB4GivenNode(Node temp , int val){
    Node prev = temp.back;
    Node newNode = new Node( val , temp , prev);
    prev.next = newNode;
    temp.back = newNode;
   }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        Node head = convert2DLL(arr);
        head = InsertB4Kth(head , 33 , 3);
        Node temp = head;
        while (temp!=null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}