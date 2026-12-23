import java.util.HashMap;

class Solution {
    public int subarraySum(int[] nums, int k) {
        // HashMap store karega: <PrefixSum, Kitni baar aaya hai>
        HashMap<Integer, Integer> map = new HashMap<>();
        
        // Shuruat mein sum 0 ek baar aa chuka hai (base case)
        map.put(0, 1);
        
        int currentSum = 0;
        int count = 0;
        
        for (int num : nums) {
            // Current prefix sum calculate karo
            currentSum += num;
            
            // Check karo ki kya (currentSum - k) pehle kabhi aaya hai
            int target = currentSum - k;
            if (map.containsKey(target)) {
                // Jitni baar target pehle aaya hai, utne naye subarrays mil gaye
                count += map.get(target);
            }
            
            // Current sum ko map mein add/update karo
            map.put(currentSum, map.getOrDefault(currentSum, 0) + 1);
        }
        
        return count;
    }
}
