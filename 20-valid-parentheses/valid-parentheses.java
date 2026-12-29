import java.util.Stack;

class Solution {
    public boolean isValid(String s) {
        // Characters store karne ke liye Stack banayenge
        Stack<Character> stack = new Stack<>();
        
        // String ke har character par loop chalayenge
        for (char c : s.toCharArray()) {
            // Agar opening bracket hai, toh stack mein push kar do
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } 
            // Agar closing bracket hai
            else {
                // Agar stack khali hai, matlab koi matching opening bracket nahi hai
                if (stack.isEmpty()) {
                    return false;
                }
                
                // Sabse upar wala opening bracket nikalo
                char top = stack.pop();
                
                // Check karo ki jodi sahi hai ya nahi
                if (c == ')' && top != '(') return false;
                if (c == '}' && top != '{') return false;
                if (c == ']' && top != '[') return false;
            }
        }
        
        // Agar saare brackets match ho gaye honge, toh stack khali hoga
        return stack.isEmpty();
    }
}
