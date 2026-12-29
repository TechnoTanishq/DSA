
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prerequisites = new int[n];

        // Store prerequisites of every node
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        int total = 1 << n;

        int[] dp = new int[total];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        // Try every possible set of processed nodes
        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            // Try selecting the next node
            for (int i = 0; i < n; i++) {

                // Already processed
                if ((mask & (1 << i)) != 0) continue;

                // Dependencies not satisfied
                if ((mask & prerequisites[i]) != prerequisites[i]) {
                    continue;
                }

                int newMask = mask | (1 << i);

                int profit = dp[mask] + score[i] * pos;

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return dp[total - 1];
    }
}
