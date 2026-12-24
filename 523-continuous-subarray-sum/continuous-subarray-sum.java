import java.util.HashMap;

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        // HashMap store karega: <Remainder, Index jahan pehli baar yeh remainder aaya>
        HashMap<Integer, Integer> map = new HashMap<>();
        
        // Base case: agar shuru se hi sum k ka multiple ban jaye
        map.put(0, -1);
        
        int currentSum = 0;
        
        for (int i = 0; i < nums.length; i++) {
            currentSum += nums[i];
            
            // Remainder nikalo
            int remainder = currentSum % k;
            
            // Check karo kya yeh remainder pehle aa chuka hai
            if (map.containsKey(remainder)) {
                int prevIndex = map.get(remainder);
                
                // Check karo ki subarray ki length kam se kam 2 hai ya nahi
                if (i - prevIndex >= 2) {
                    return true;
                }
            } else {
                // Sirf tabhi put karo jab remainder pehli baar aaya ho (purana index safe rakhne ke liye)
                map.put(remainder, i);
            }
        }
        
        return false;
    }
}
