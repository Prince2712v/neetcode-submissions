/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeTwoLists(ListNode head1, ListNode head2) {
        ListNode prince = new ListNode(-1);
        ListNode dummy = prince;
        ListNode temp1 = head1;
        ListNode temp2 = head2;
        // if(head1 ==null && head2 ==null) return head1;
        if(head1 ==null){ return head2;}
        if(head2 ==null){ return head1;}
        while(temp1!=null && temp2 !=null){
            if(temp1.val>temp2.val){
                dummy.next = temp2;
                dummy = temp2;
                temp2 = temp2.next;
                if(temp2 ==null) dummy.next = temp1;
            }
            else{
                dummy.next = temp1;
                dummy = temp1;
                temp1 = temp1.next;
                if(temp1 ==null) dummy.next = temp2;
            }
        }
     return prince.next;
    }
}