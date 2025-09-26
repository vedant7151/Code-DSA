public class MiddleofLL {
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
    
    public static ListNode middleNode(ListNode head) {
        if (head == null) {
            return null;
        }
        ListNode slow = head;
        ListNode fast = head;

        while (slow != null && fast != null) {
            if (fast.next == null) {
                break;
            }
            slow = slow.next;
            fast = fast.next.next;

        }
        
        return slow;
    }

    
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        ListNode head = create(arr);
        head = middleNode(head);
        ListNode temp = head;
        while (temp != null) {
            System.out.println(temp.val);
            temp = temp.next;
        }
    }
}
