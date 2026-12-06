class Solution {
    public int xorOperation(int n, int start) {
        int num = 0;
        for(int i=0; i<n; i++){
            num^=(start + 2 * i);
        }
        return num;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna