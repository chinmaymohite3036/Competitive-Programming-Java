class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            long minVal = Long.MAX_VALUE;
            long pn = prefNums[i];
            long pc = prefCost[i];

            for (int j = 0; j < i; j++) {
                long remCost = totalCost - prefCost[j];
                long cur = dp[j] + pn * (pc - prefCost[j]) + (long) k * remCost;
                if (cur < minVal) {
                    minVal = cur;
                }
            }

            dp[i] = minVal;
        }

        return dp[n];
    }
}