public class sortll {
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
        ListNode fast = head.next;

        while (slow != null && fast != null) {
            if (fast.next == null) {
                break;
            }
            slow = slow.next;
            fast = fast.next.next;

        }
        
        return slow;
    }

    public static ListNode merrgeLL(ListNode left , ListNode right ){
        ListNode dummyNode = new ListNode(-1);
        ListNode temp = dummyNode;
        while (left!= null && right != null) {
            if (left.val > right.val) {
                temp.next = right;
                right = right.next;
            }
            else{
                temp.next = left;
                left = left.next;
            }
            temp = temp.next;
        }
        if (left != null) {
            temp.next = left;
        }
        else{
            temp.next = right;
        }
        return dummyNode.next;
    }

    public static ListNode sortList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }

        ListNode middle = middleNode(head);
        ListNode rightHead = middle.next;
        middle.next = null;
        ListNode leftHead = head;
        
        leftHead = sortList(leftHead);
        rightHead = sortList(rightHead);
        return merrgeLL(leftHead, rightHead);
    }
    public static void main(String[] args) {
        int arr[] = {4,2,1,3};
        ListNode head = create(arr);
        head = sortList(head);
        ListNode temp = head;
        while (temp != null) {
            System.out.println(temp.val);
            temp = temp.next;
        }
    }
}
