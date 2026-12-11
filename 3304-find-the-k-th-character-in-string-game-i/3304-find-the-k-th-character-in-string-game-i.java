class Solution {
    public char kthCharacter(int k) {
        int s = 0;
        int n = k - 1;
        while(n > 0){
            s += n & 1;
            n >>= 1;
        }
        return (char) ('a' + s);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna