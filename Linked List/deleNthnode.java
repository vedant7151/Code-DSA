

public class deleNthnode {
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

    public static ListNode DeleteKthNode(ListNode head  , int k){
        if (head ==null ) {
            return head;
        }
        if (k==1) {
            return head.next;
        }
        ListNode temp = head;
        ListNode prev = null;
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

    public static ListNode dele(ListNode head , int n){

        ListNode temp = reverseList(head);
        temp = DeleteKthNode(temp, n);
        temp = reverseList(temp);


        return temp;
    }

    public static ListNode deleMiddle(ListNode head){

        ListNode slow = head ;
        ListNode fast = head;
        ListNode prev = null;
        while (slow != null && fast != null) {
            if (fast.next == null) {
                break;
            }
            prev = slow;
            slow = head.next ;
            fast = head.next.next;
        }
        prev.next = slow.next;
        return head;
    }
    public static void main(String[] args) { 
        int arr[] = {1,2,3,4,5};
        ListNode head = create(arr);
        head = deleMiddle(head);
        ListNode temp = head;
        while (temp != null) {
            System.out.println(temp.val);
            temp = temp.next;
        }
    }
}

