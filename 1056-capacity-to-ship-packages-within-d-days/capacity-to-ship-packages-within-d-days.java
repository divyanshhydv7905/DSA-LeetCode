class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0;
        int high = 0;
        
        // 1. Range nikalo: low = max element, high = sum of all elements
        for (int w : weights) {
            low = Math.max(low, w);
            high += w;
        }
        
        // 2. Answer ki range (low se high) par Binary Search lagao
        while (low < high) {
            int mid = low + (high - low) / 2;
            
            // Check karo ki 'mid' capacity ke saath kitne din lagenge
            if (canShip(weights, days, mid)) {
                // Agar 'days' ya usse kam din mein kaam ho raha hai,
                // toh yeh valid answer hai, par aur chhoti capacity dhoondho
                high = mid;
            } else {
                // Agar zyada din lag rahe hain, toh capacity badhani padegi
                low = mid + 1;
            }
        }
        
        return low;
    }
    
    // Helper function: Check karta hai ki 'capacity' ke saath 'days' mein shipment ho jayega ya nahi
    private boolean canShip(int[] weights, int days, int capacity) {
        int daysNeeded = 1;
        int currentLoad = 0;
        
        for (int w : weights) {
            // Agar current package daalne se capacity cross ho rahi hai
            if (currentLoad + w > capacity) {
                daysNeeded++;      // Agle din bhejna padega
                currentLoad = w;   // Naye din ka load is package se shuru hoga
            } else {
                currentLoad += w;  // Isi din ki ship mein load kar do
            }
        }
        
        return daysNeeded <= days;
    }
}
