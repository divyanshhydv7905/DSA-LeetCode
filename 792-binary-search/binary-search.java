class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        
        // Jab tak search space valid hai
        while (low <= high) {
            // Beech ka index nikalo
            int mid = low + (high - low) / 2;
            
            // Case 1: Target mil gaya
            if (nums[mid] == target) {
                return mid;
            }
            // Case 2: Target right side mein hai
            else if (nums[mid] < target) {
                low = mid + 1;
            }
            // Case 3: Target left side mein hai
            else {
                high = mid - 1;
            }
        }
        
        // Agar target array mein hai hi nahi
        return -1;
    }
}
