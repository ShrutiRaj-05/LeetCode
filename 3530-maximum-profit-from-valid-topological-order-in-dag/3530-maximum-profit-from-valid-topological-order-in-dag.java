
import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prerequisites = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];

        Arrays.fill(dp, Integer.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                if ((prerequisites[i] & mask) == prerequisites[i]) {

                    int newMask = mask | (1 << i);

                    int newProfit = dp[mask] + score[i] * position;

                    dp[newMask] = Math.max(dp[newMask], newProfit);
                }
            }
        }

        return dp[totalMasks - 1];
    }
}
