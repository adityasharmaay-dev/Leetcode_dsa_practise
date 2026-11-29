class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size = 0;
        ListNode temp = head;
        while(temp!=null){
            size++;
            temp = temp.next;
        }

        ListNode dummy = new ListNode(0, head);
        int move = size - n + 1;
        ListNode prev = dummy;

        for(int i=1; i<move; i++){
            prev = prev.next;
        }

        prev.next = prev.next.next;
        return dummy.next;
    }
}