
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        // Step 1: Calculate prefix sums
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long totalCost = prefixCost[n];

        // Step 2: DP array
        long[] dp = new long[n + 1];

        long INF = Long.MAX_VALUE / 4;

        java.util.Arrays.fill(dp, INF);

        dp[0] = 0;

        // Step 3: Try every possible last subarray
        for (int i = 1; i <= n; i++) {

            // Extra cost for creating a cut after position i-1
            long cutCost = 0;

            if (i < n) {
                cutCost = (long) k * (totalCost - prefixCost[i]);
            }

            for (int j = 0; j < i; j++) {

                // Cost sum of subarray [j ... i-1]
                long segmentCost = prefixCost[i] - prefixCost[j];

                // Sum of nums from index 0 to i-1
                long numSum = prefixNums[i];

                // Cost of this segment (without k * group number)
                long currentCost = numSum * segmentCost;

                // Update DP
                dp[i] = Math.min(
                    dp[i],
                    dp[j] + currentCost + cutCost
                );
            }
        }

        // Add the common base cost
        return (long) k * totalCost + dp[n];
    }
}
