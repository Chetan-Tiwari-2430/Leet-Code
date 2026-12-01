import java.util.Stack;
class Solution {
    public int[] dailyTemperatures(int[] temp) {
        Stack<int[]> stack = new Stack<>();
        int n = temp.length -1;
        int[] result = new int[n+1];
        for(int i = n; i >= 0; i--){
            while(!stack.isEmpty() && temp[i] >= stack.peek()[1]){
                stack.pop();
            }
           if(!stack.isEmpty() && temp[i] < stack.peek()[1]){
                result[i] = stack.peek()[0] - i;
           }
            int[] ans = {i,temp[i]};
            stack.push(ans);
        }
        return result;
    }
}