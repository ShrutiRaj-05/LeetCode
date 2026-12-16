
class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Calculate longest non-decreasing subarray ending at i
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Calculate longest non-decreasing subarray starting at i
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int ans = 1;

        // Without replacement
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        // Try replacing each element
        for (int i = 0; i < n; i++) {

            int L = (i > 0) ? left[i - 1] : 0;
            int R = (i < n - 1) ? right[i + 1] : 0;

            int best = Math.max(L + 1, R + 1);

            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                best = L + 1 + R;
            }

            ans = Math.max(ans, best);
        }

        return ans;
    }
}
