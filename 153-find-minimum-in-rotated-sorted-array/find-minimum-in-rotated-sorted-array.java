class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        
        // Jab tak low aur high ek hi element par nahi aa jaate
        while (low < high) {
            int mid = low + (high - low) / 2;
            
            // Agar mid wala element aakhri element se bada hai,
            // toh minimum element pakka mid ke right side mein hai
            if (nums[mid] > nums[high]) {
                low = mid + 1;
            } 
            // Warna minimum element ya toh mid khud hai, ya uske left mein hai
            else {
                high = mid;
            }
        }
        
        // Loop khatam hone par low aur high dono minimum element par honge
        return nums[low];
    }
}
