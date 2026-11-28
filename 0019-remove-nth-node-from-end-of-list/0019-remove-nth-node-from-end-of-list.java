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
    public ListNode removeNthFromEnd(ListNode head, int n) {
      if( head == null ){
        return null; 
      }
        
        int size = 0 ; 
        ListNode curr = head ; 
        while( curr != null ){
            curr = curr.next ; 
            size++ ; 
        }
        if( n == size )return head.next; 
        int  move = size - n ; 
        int count = 1 ; 
        ListNode tr = head ; 
        while( count < move  ){
            tr = tr.next ; 
            count++ ; 
        }
        tr.next = tr.next.next ; 
        return head ; 
        
    }
}