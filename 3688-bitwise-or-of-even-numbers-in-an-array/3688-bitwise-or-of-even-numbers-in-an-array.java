class Solution {
    public int evenNumberBitwiseORs(int[] nums) {
        int n = 0;
        for(int i : nums){
            if(i % 2 == 0){
                n |= i;
            }
        }
        return n;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna