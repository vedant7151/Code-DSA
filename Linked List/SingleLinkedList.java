public class SingleLinkedList {

    //Basic class definition of a node
    static class Node {
    int data;
    Node next;

    Node(int data1 , Node next1){
        this.data = data1;
        this.next = next1;
    }

    Node(int data1){
        this.data = data1;
        this.next = null;
    }

    }
    
    //Creation of List
    public static Node convert2Array(int arr[]){
    Node head = new Node(arr[0]);
    Node mover = head;

    for (int i = 1; i < arr.length; i++) {
        Node temp = new Node(arr[i]);
        mover.next = temp;
        mover = temp;
    }

    return head;
    }
    
    public static void LLTraversalNCnt(Node head){
        Node temp = head;
        int cnt = 0;

        while (temp!=null) {
            System.out.println(temp.data);
            temp = temp.next;
            cnt++;
        }
        System.out.println("The length is" + cnt);
    }
    //Check the element
    public static boolean Checkelement(Node head , int val){
        if (head ==null ) {
            return false;
        }
    Node temp = head;
    while (temp != null) {
        if (temp.data == val ) {
            return true;
        }
            temp = temp.next;
        }

    return false;
    }
 
    //delete at head
    public static Node DeleteNodeHead(Node head ){

        if (head ==null) {
            return head;
        }

        return head.next;
    }

    //delete at tail
    public static Node DeleteNodeTail(Node head ){
        if (head ==null || head.next == null) {
            return head;
        }

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;

        return head;
    }

    //delete at a position
    public static Node DeleteKthNode(Node head  , int k){
        if (head ==null ) {
            return head;
        }
        if (k==1) {
            return head.next;
        }
        Node temp = head;
        Node prev = null;
        int cnt = 0;
        while (temp != null) {
            cnt ++ ;
            if (cnt == k) {
                prev.next = prev.next.next;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }

    //delete before a value
    public static Node DeleteValueNode(Node head  , int k){
        if (head ==null ) {
            return head;
        }
        if (head.data == k) {
            return head.next;
        }
        Node temp = head;
        Node prev = null;

        while (temp != null) {
    
            if (temp.data == k) {
                prev.next = prev.next.next;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }
    
    //Insert at head
    public static Node InsertHead(Node head , int val){

        if (head ==null ) {
            return new Node(val);
        }
        // Node newHead = new Node(val);
        // newHead.next = head;
        // head = newHead;
        // return head;
        return new Node(val, head);
    }

    //Insert at tail
    public static Node InsertTail(Node head , int val){
        if (head ==null ) {
            return new Node(val);
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = new Node(val);
        return head;
    }

    //Insert at Kth position
    public static Node InsertKth(Node head , int k,int val){
        if (head ==null ) {
            return new Node(val);
        }
        if (k==1) {
             return new Node(val, head);
        }
        Node temp = head;
        Node prev = null;
        int cnt = 0;
        while (temp != null) {
            cnt ++ ;
            if (cnt == k) {
               Node newNode = new Node(val);
               newNode.next = temp;
               prev.next = newNode;
               break;
            }
            prev = temp;
            temp = temp.next;
        }

        if ( k > cnt) {
            System.out.println("Cannot Inssert");
            return null;
        }

        return head;
    }
    
    //Insert before a value
    public static Node InsertBeforeVal(Node head , int ele , int val){
        if (head == null) {
            return null;
        }

        if (head.data == val) {
            return new Node(ele, head);
        }

        Node temp = head;

        while (temp.next != null) {
            if (temp.next.data == val) {
                Node x = new Node(ele , temp.next);
                temp.next = x;
                break;
            }
            temp = temp.next;
        }

        return head;
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        Node head = convert2Array(arr);
        Node newhead = InsertBeforeVal(head, 33, 6);
        Node temp = newhead;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }

    }
}