import java.util.Stack;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        // By default sab jagah 0 hoga
        int[] answer = new int[n];
        
        // Stack mein hum dinon ke INDICES store karenge
        Stack<Integer> stack = new Stack<>();
        
        for (int i = 0; i < n; i++) {
            // Jab tak aaj ka temperature stack ke top wale din se zyada hai
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevDay = stack.pop();
                // Dono dinon ke index ka difference hi waiting days hai
                answer[prevDay] = i - prevDay;
            }
            
            // Aaj ke din ka index stack mein daal do
            stack.push(i);
        }
        
        return answer;
    }
}
