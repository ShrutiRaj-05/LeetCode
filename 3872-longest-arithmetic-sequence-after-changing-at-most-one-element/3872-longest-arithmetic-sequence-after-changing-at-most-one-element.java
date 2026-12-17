class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] leftLen = new int[n];
        leftLen[0] = 1;
        leftLen[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                leftLen[i] = leftLen[i - 1] + 1;
            } else {
                leftLen[i] = 2;
            }
            ans = Math.max(ans, leftLen[i]);
        }

        int[] rightLen = new int[n];
        rightLen[n - 1] = 1;
        rightLen[n - 2] = 2;
        ans = Math.max(ans, rightLen[n - 2]);

        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                rightLen[i] = rightLen[i + 1] + 1;
            } else {
                rightLen[i] = 2;
            }
            ans = Math.max(ans, rightLen[i]);
        }

        // Extend subarrays by replacing an endpoint
        for (int i = 0; i < n; i++) {
            if (i + 1 < n) {
                ans = Math.max(ans, 1 + rightLen[i + 1]);
            }
            if (i - 1 >= 0) {
                ans = Math.max(ans, 1 + leftLen[i - 1]);
            }
        }

        // Merge subarrays by replacing nums[i]
        for (int i = 1; i < n - 1; i++) {
            int l = leftLen[i - 1];
            int r = rightLen[i + 1];
            long span = (long) nums[i + 1] - nums[i - 1];

            long dLeft = l >= 2 ? (long) nums[i - 1] - nums[i - 2] : 0;
            long dRight = r >= 2 ? (long) nums[i + 2] - nums[i + 1] : 0;

            if (l >= 2 && r >= 2 && dLeft == dRight && span == 2 * dLeft) {
                ans = Math.max(ans, l + 1 + r);
            }
            if (l >= 2 && span == 2 * dLeft) {
                ans = Math.max(ans, l + 2);
            }
            if (r >= 2 && span == 2 * dRight) {
                ans = Math.max(ans, r + 2);
            }
            if (span % 2 == 0) {
                ans = Math.max(ans, 3);
            }
        }

        return ans;
    }
}
