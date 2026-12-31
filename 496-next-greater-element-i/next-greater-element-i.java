import java.util.HashMap;
import java.util.Stack;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        // Map store karega: <Element, Uska Next Greater Element>
        HashMap<Integer, Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        
        // 1. Pehle nums2 ke har element ka Next Greater Element nikal kar map mein daalo
        for (int num : nums2) {
            // Jab tak current number stack ke top se bada hai,
            // tab tak stack ke elements ko unka next greater milta rahega
            while (!stack.isEmpty() && num > stack.peek()) {
                map.put(stack.pop(), num);
            }
            // Current number ko stack mein daal do taaki yeh bhi apna next greater dhoondh sake
            stack.push(num);
        }
        
        // 2. Ab nums1 ke har element ka answer map se utha lo
        int[] ans = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            // Agar map mein nahi mila toh iska matlab koi greater element nahi tha (-1)
            ans[i] = map.getOrDefault(nums1[i], -1);
        }
        
        return ans;
    }
}
