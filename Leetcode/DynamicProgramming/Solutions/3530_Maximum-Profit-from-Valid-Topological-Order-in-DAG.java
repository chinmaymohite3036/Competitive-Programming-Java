class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= (1 << e[0]);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                int bit = 1 << i;
                if ((mask & bit) == 0 && (mask & prereq[i]) == prereq[i]) {
                    int nextMask = mask | bit;
                    int candidate = dp[mask] + pos * score[i];
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[totalMasks - 1];
    }
}