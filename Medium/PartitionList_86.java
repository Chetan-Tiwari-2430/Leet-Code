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
    public ListNode partition(ListNode head, int x) {
        ListNode dummy = new ListNode(-1);
        ListNode larger = dummy;
        ListNode result = new ListNode(-1);
        ListNode answer = result;
        ListNode curr = head;
        while(curr != null){
            if(curr.val >= x){
                dummy.next = new ListNode(curr.val);
                dummy = dummy.next;
                
            }else{
                result.next = new ListNode(curr.val);
                result = result.next;
                
            }
            curr = curr.next;
        }
        result.next = larger.next;
        return answer.next;

    }
}