import java.util.Stack;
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
    public ListNode removeNodes(ListNode head) {
        Stack<ListNode> stack = new Stack();
        ListNode temp = head;

        while(temp != null){
            while(!stack.isEmpty() && temp.val > stack.peek().val){
                stack.pop();
            }
            stack.push(temp);
            temp = temp.next;
        }

        ListNode dummy = new ListNode(stack.pop().val);
        while(!stack.isEmpty()){
            ListNode ans = new ListNode(stack.pop().val);
            ans.next = dummy;
            dummy = ans;
        }
        return dummy;
    }
}