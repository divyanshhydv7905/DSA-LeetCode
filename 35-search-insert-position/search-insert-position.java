class Solution {
    public int searchInsert(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            // Agar target mil gaya toh seedha uska index return karo
            if (nums[mid] == target) {
                return mid;
            } 
            // Target right side mein hai
            else if (nums[mid] < target) {
                low = mid + 1;
            } 
            // Target left side mein hai
            else {
                high = mid - 1;
            }
        }
        
        // Agar target nahi mila, toh 'low' hi uski sahi insert position hai
        return low;
    }
}
