class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        Set<Integer> temp = new HashSet<>();
        for(int i: nums1){
            set.add(i);
        }
        for(int i: nums2){
            if(set.contains(i)){
                temp.add(i);
            }
        }
        int[] arr = new int[temp.size()];
        int i = 0;
        for(int j: temp){
            arr[i++] = j;
        }
        return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna