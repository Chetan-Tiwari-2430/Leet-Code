import java.util.Stack;

class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        int push = 0;
        int pop = 0;
        int i = 0;
        Stack<Integer> stack = new Stack<>();
        
        while(i < pushed.length + popped.length){
            if(stack.isEmpty()){
                stack.push(pushed[push]);
                push++;
            }else if(stack.peek() == popped[pop]){
                stack.pop();
                pop++;
            }else if(push != pushed.length){
                stack.push(pushed[push++]);
            }
            i++;
        }
        return stack.isEmpty();
    }
}