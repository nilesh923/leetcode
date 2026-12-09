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
    public void swphelp(ListNode prev, ListNode head) {
        if(head == null || head.next == null){
            return;
        }
         ListNode curr = head;
         ListNode second = curr.next;
         curr.next = second.next;
         second.next = curr;
         prev.next = second;
        //prev = curr;
        //head = prev.next;
        swphelp(curr,curr.next);
    }

    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode p = dummy;
        swphelp(p,head);
        return dummy.next;

    }
}