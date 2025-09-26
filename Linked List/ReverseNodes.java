import org.w3c.dom.Node;

public class ReverseNodes {
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}

        ListNode(int val){ 
            this.val = val; 
        }

        ListNode(int val, ListNode next) { 
            this.val = val; 
            this.next = next; 
        }
    }

    public static ListNode create(int arr[]){
        ListNode head = new ListNode(arr[0]);
        ListNode prev = head;
        for (int i = 1; i < arr.length; i++) {
            ListNode temp = new ListNode(arr[i]);
            prev.next = temp;
            prev = temp;
        }
        
        return head;
    }

    public static ListNode reverseList(ListNode head) {

        if (head == null) {
            return head;
        }
        ListNode temp = null;
        ListNode current = head;
        

        while (current != null) {
            ListNode rand = current.next;
            current.next = temp;

            temp = current;
            current = rand;
        }

        return temp;
    }
    
    public static ListNode getKth(ListNode temp , int k){
        k-=1;
        while (temp != null && k > 0) {
            k--;
            temp = temp.next;
        }
        return temp;
    }
    
    public static ListNode reverseKGroup(ListNode head, int k) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode temp = head;
        ListNode prevLast = null;

        while (temp != null) {
            
           
            ListNode kThNode = getKth(temp, k);
            
        
            if (kThNode == null) {
               

                if (prevLast != null) {
                    prevLast.next = temp;
                }
                

                break;
            }
            
    
            ListNode nextNode = kThNode.next;
            
  
            kThNode.next = null;
            
            ListNode newStart = reverseList(temp);
            
            if (temp == head) {
                head = newStart;
            } else {
                prevLast.next = newStart;
            }

            prevLast = temp;
            
            temp = nextNode;
        }
        

        return head;
    }



    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        ListNode head = create(arr);   
        head = reverseKGroup(head, 3);
        ListNode temp = head;
        while (temp != null) {
            System.out.println(temp.val);
            temp = temp.next;
        }
    }
}
