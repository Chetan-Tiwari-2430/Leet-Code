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
import java.util.Stack;
class Solution {
    public ListNode doubleIt(ListNode head) {
        ListNode curr = head;
        int carry = 0;
        Stack<ListNode> stack = new Stack<>();
        while(curr != null){
            stack.push(curr);
            curr = curr.next;
        }

        while(!stack.isEmpty()){
            ListNode temp = stack.pop();
            int n = temp.val * 2;
            if(carry != 0){
                n += carry;
                carry = 0;
            }
            if(n > 9){
                temp.val = n %10;
                carry = n /10;
            }else{
                temp.val = n;
            }
        }
        if(carry != 0){
            ListNode dummy = new ListNode(carry);
            dummy.next = head;
            return dummy;
        }
        return head;
    }
}