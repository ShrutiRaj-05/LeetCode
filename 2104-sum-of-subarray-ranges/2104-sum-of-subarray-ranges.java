
class Solution {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;
        long sum = 0;

        // Choose the starting index
        for (int i = 0; i < n; i++) {

            int min = nums[i];
            int max = nums[i];

            // Extend the subarray
            for (int j = i; j < n; j++) {

                // Update minimum and maximum
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);

                // Add the range
                sum += (long) max - min;
            }
        }

        return sum;
    }
}
